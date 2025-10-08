package xq2;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;
import org.json.JSONException;
import sf2.r1;

/* loaded from: classes2.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f426985d;

    /* renamed from: e */
    public final /* synthetic */ MegaVideoFeedInfo f426986e;

    /* renamed from: f */
    public final /* synthetic */ long f426987f;

    /* renamed from: g */
    public final /* synthetic */ String f426988g;

    /* renamed from: h */
    public final /* synthetic */ boolean f426989h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p pVar, MegaVideoFeedInfo megaVideoFeedInfo, long j16, String str, boolean z16) {
        super(0);
        this.f426985d = pVar;
        this.f426986e = megaVideoFeedInfo;
        this.f426987f = j16;
        this.f426988g = str;
        this.f426989h = z16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        Activity activity = this.f426985d.f427036f;
        if (activity != null) {
            r1 r1VarD = sq2.i.d(this.f426986e);
            int i16 = (int) this.f426987f;
            String userName = this.f426988g;
            kotlin.jvm.internal.o.g(userName, "userName");
            Intent intent = new Intent();
            intent.putExtra("key_to_comment_scene", i16);
            intent.putExtra("finder_username", userName);
            intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
            fz.e(jz.f126821y1, activity, intent, r1VarD != null ? r1VarD.getItemId() : 0L, null, 0, 0, false, 0, 224, null);
            if (this.f426989h) {
                d05.z zVar = d05.z.f207384a;
                if (!(activity instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c1 c1VarA = zVar.a((AppCompatActivity) activity).a(FinderProfileDrawerUIC.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ((FinderProfileDrawerUIC) c1VarA).D3(intent, 0);
            } else {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(activity, intent);
            }
        }
        return oh5.f0.f319900a;
    }
}
