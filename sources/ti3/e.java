package ti3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import ei3.k;
import ei3.v;
import ii3.u;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import ki3.r2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import ui3.z;

/* loaded from: classes12.dex */
public final class e implements View.OnClickListener, r2 {

    /* renamed from: d */
    public final ViewGroup f364767d;

    /* renamed from: e */
    public final z f364768e;

    /* renamed from: f */
    public final boolean f364769f;

    /* renamed from: g */
    public final ImageView f364770g;

    /* renamed from: h */
    public final View f364771h;

    /* renamed from: i */
    public final oh5.g f364772i;

    /* renamed from: m */
    public final h f364773m;

    /* renamed from: n */
    public AudioCacheInfo f364774n;

    /* renamed from: o */
    public k f364775o;

    /* renamed from: p */
    public final boolean f364776p;

    public e(ViewGroup parent, z status, boolean z16) {
        o.g(parent, "parent");
        o.g(status, "status");
        this.f364767d = parent;
        this.f364768e = status;
        this.f364769f = z16;
        View viewFindViewById = parent.findViewById(R.id.d7_);
        o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = parent.findViewById(R.id.d7a);
        o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        this.f364770g = imageView2;
        View viewFindViewById3 = parent.findViewById(R.id.d7b);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f364771h = viewFindViewById3;
        this.f364772i = oh5.h.a(new d(this));
        Context context = parent.getContext();
        o.f(context, "getContext(...)");
        this.f364773m = new h(context);
        this.f364775o = new k();
        this.f364776p = true;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_show_mediacomponent_audio, true);
        this.f364776p = zNa;
        m2.j("MicroMsg.EditAddMusicPlugin", "forceEnable " + zNa, null);
        imageView2.setImageDrawable(parent.getContext().getResources().getDrawable(R.raw.popvideo_post_selected));
        imageView.setImageDrawable(gk.e(parent.getContext(), R.raw.icons_filled_music, -1));
        imageView.setOnClickListener(this);
        if (zNa) {
            b().setOnVisibleChangeCallback(new a(this));
            b().setCallback(new b(this));
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/music/EditAddMusicPlugin", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/recordvideo/plugin/music/EditAddMusicPlugin", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void a() {
        k kVar = this.f364775o;
        if (kVar.f221642f == v.f221696d && kVar.f221641e) {
            b().setShow(true);
        }
    }

    public final IAudioPanelView b() {
        return (IAudioPanelView) this.f364772i.getValue();
    }

    public final boolean c() {
        return b().getMuteOrigin();
    }

    @Override // ki3.r2
    public void o() {
        y64.v vVar = this.f364773m.f364783c;
        if (vVar != null) {
            vVar.C(true);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (!b().isShow()) {
            return false;
        }
        b().back();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/music/EditAddMusicPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!i9.SessionMusic.k(view != null ? view.getContext() : null, null)) {
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/music/EditAddMusicPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        b().setShow(true);
        yi3.h hVar = yi3.h.f437076a;
        yi3.h.c(hVar, "KEY_CLICK_MUSIC_COUNT_INT", 0, 2, null);
        hVar.b(6);
        hVar.d(5);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/music/EditAddMusicPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onDetach() {
        b().reset();
        u uVar = ii3.v.f270414h;
        ii3.v vVar = ii3.v.f270415i;
        if (vVar != null) {
            vVar.a();
        }
    }

    @Override // ki3.r2
    public void onPause() {
        m2.j("MicroMsg.EditAddMusicPlugin", "pauseAudio", null);
        this.f364773m.a();
    }

    @Override // ki3.r2
    public void onResume() {
        if (b().getWithMusic()) {
            m2.j("MicroMsg.EditAddMusicPlugin", "resumeMusic", null);
            this.f364773m.e();
        }
    }

    @Override // ki3.r2
    public void release() {
        reset();
        this.f364774n = null;
        this.f364773m.d();
        b().destroy();
    }

    @Override // ki3.r2
    public void reset() {
        this.f364770g.setVisibility(8);
        View view = this.f364771h;
        o.g(view, "view");
        view.setTag(R.id.nl, is4.a.r(view.getContext(), R.string.h0));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f364776p) {
            View view = this.f364771h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/music/EditAddMusicPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/music/EditAddMusicPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // ki3.r2
    public void w() {
        y64.v vVar;
        if (!b().getWithMusic() || (vVar = this.f364773m.f364783c) == null) {
            return;
        }
        vVar.C(false);
    }
}
