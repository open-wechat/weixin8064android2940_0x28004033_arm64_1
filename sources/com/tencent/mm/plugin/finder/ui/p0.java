package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.bb2;

/* loaded from: classes9.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f121896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f121897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumUI f121898f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ bb2 f121899g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ii3.q0 f121900h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f121901i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(boolean z16, String str, FinderAlbumUI finderAlbumUI, bb2 bb2Var, ii3.q0 q0Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        super(0);
        this.f121896d = z16;
        this.f121897e = str;
        this.f121898f = finderAlbumUI;
        this.f121899g = bb2Var;
        this.f121900h = q0Var;
        this.f121901i = r3Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        boolean z16;
        if (this.f121896d) {
            String str = this.f121897e;
            if (!com.tencent.mm.vfs.w6.k(str) || com.tencent.mm.vfs.w6.l(str) <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.AlbumUI", "onHeaderClicked: download file error", null);
            } else {
                int i16 = FinderAlbumUI.f120802m2;
                FinderAlbumUI finderAlbumUI = this.f121898f;
                finderAlbumUI.getClass();
                StringBuilder sb6 = new StringBuilder("enterFollowMusicTake() called with: musicInfo = ");
                bb2 bb2Var = this.f121899g;
                sb6.append(bb2Var);
                sb6.append(", audioInfo = ");
                ii3.q0 q0Var = this.f121900h;
                sb6.append(q0Var);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", sb6.toString(), null);
                Intent intent = new Intent();
                intent.putExtra("key_finder_post_router", 2);
                String string = bb2Var.getString(12);
                if (string == null) {
                    string = "";
                }
                intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID", string);
                intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PATH", ((AudioCacheInfo) q0Var).f146500i);
                intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO", bb2Var.toByteArray());
                intent.putExtra("KEY_FINDER_POST_BGM_IF_ORIGIN", false);
                intent.putExtra("KEY_FINDER_POST_ORIGIN_BGM_URL", bb2Var.getString(5));
                intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_NAME", String.valueOf(bb2Var.getString(2)));
                intent.putExtra("key_finder_post_from", finderAlbumUI.getIntent().getIntExtra("key_finder_post_from", 5));
                intent.putExtra("key_finder_post_id", finderAlbumUI.f120803c2);
                intent.putExtra("KEY_FINDER_POST_MUSIC_NEED_FINISH", true);
                ((w00.e) bv4.n0.c(w00.e.class)).getClass();
                AppCompatActivity context = finderAlbumUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                Integer numValueOf = Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.audio.k1.CTRL_INDEX);
                if (gp.b.g(context) || gp.b.C(context) || gp.b.v(context) || gp.b.c(context, true)) {
                    com.tencent.mm.sdk.platformtools.m2.j("LogPost.FinderPostChecker", "camera check false", null);
                    z16 = false;
                } else {
                    z16 = true;
                }
                if (z16) {
                    d05.z zVar = d05.z.f207384a;
                    String str2 = ((jz) zVar.a(context).a(jz.class)).f126832o;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = ((jz) zVar.a(context).a(jz.class)).f126833p;
                    if (str3 == null) {
                        str3 = "";
                    }
                    intent.putExtra("key_finder_context_id", str2);
                    intent.putExtra("key_finder_session_id", str3);
                    intent.setClass(context, FinderPostRouterUI.class);
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(iIntValue));
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderPostRouterUINoClearTop", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Integer;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent);
                        Collections.reverse(arrayList2);
                        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderPostRouterUINoClearTop", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context.startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(context, "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderPostRouterUINoClearTop", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/Integer;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                    context.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterFinderPostRouterUINoClearTop cameraCheck false!", null);
                }
                pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
                JSONObject jSONObject = new JSONObject();
                String string2 = bb2Var.getString(12);
                jSONObject.put("songid", string2 != null ? string2 : "");
                ((dz0.a8) i9Var).Ia("material_shot", 1, jSONObject, ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(finderAlbumUI));
            }
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f121901i;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
