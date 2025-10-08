package qb4;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class k extends ki3.a implements View.OnClickListener, tb4.b0, tb4.a0, tb4.c0 {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f335312f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f335313g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f335314h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f335315i;

    /* renamed from: m, reason: collision with root package name */
    public final View f335316m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f335317n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f335318o;

    /* renamed from: p, reason: collision with root package name */
    public final ti3.h f335319p;

    /* renamed from: q, reason: collision with root package name */
    public final View f335320q;

    /* renamed from: r, reason: collision with root package name */
    public AudioCacheInfo f335321r;

    /* renamed from: s, reason: collision with root package name */
    public final ei3.k f335322s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f335323t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f335324u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f335325v;

    /* renamed from: w, reason: collision with root package name */
    public long f335326w;

    /* renamed from: x, reason: collision with root package name */
    public final List f335327x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f335328y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ViewGroup parent, ui3.z status, boolean z16) throws Resources.NotFoundException {
        String str;
        View view;
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f335312f = parent;
        this.f335313g = z16;
        View viewFindViewById = parent.findViewById(R.id.d7_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f335314h = imageView;
        View viewFindViewById2 = parent.findViewById(R.id.d7a);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        this.f335315i = imageView2;
        View viewFindViewById3 = parent.findViewById(R.id.d7b);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f335316m = viewFindViewById3;
        this.f335317n = oh5.h.a(new i(this));
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f335319p = new ti3.h(context);
        View viewFindViewById4 = parent.findViewById(R.id.f43484o83);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f335320q = viewFindViewById4;
        ei3.k kVar = new ei3.k();
        this.f335322s = kVar;
        this.f335323t = true;
        this.f335325v = true;
        this.f335326w = -1L;
        this.f335327x = new ArrayList();
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_show_mediacomponent_audio, true);
        this.f335323t = zNa;
        E(Integer.valueOf(R.drawable.f37735fm), null, null, -1);
        m2.j("MicroMsg.EditAddMusicPlugin", "forceEnable " + zNa, null);
        imageView2.setImageDrawable(parent.getContext().getResources().getDrawable(R.raw.popvideo_post_selected));
        imageView.setImageDrawable(gk.e(parent.getContext(), R.raw.icons_filled_sound, -1));
        imageView.setOnClickListener(this);
        if (zNa) {
            A().setOnVisibleChangeCallback(new d(status, this));
            A().setCallback(new e(status, this, (Bundle) ((oh5.n) kVar.f221643g).getValue(), com.tencent.mm.plugin.vlog.model.i0.f165543f));
            str = "MicroMsg.EditAddMusicPlugin";
            view = viewFindViewById4;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            str = "MicroMsg.EditAddMusicPlugin";
            view = viewFindViewById4;
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        A().enableSelectFinderVideo(com.tencent.mm.plugin.vlog.model.v0.a());
        m2.j(str, "get shouldShowSelectFinderVideoTooltip " + A(), null);
        if (!A().getShouldShowSelectFinderVideoRedDot()) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            View view2 = view;
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        View view3 = view;
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/recordvideo/plugin/parent/IRecordStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.postDelayed(new f(this), 5000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void K(qb4.k r21, fn0.b r22, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r23, boolean r24, boolean r25, boolean r26, int r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb4.k.K(qb4.k, fn0.b, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, boolean, boolean, boolean, int, java.lang.Object):void");
    }

    public final IAudioPanelView A() {
        return (IAudioPanelView) this.f335317n.getValue();
    }

    public final boolean B() {
        return A().getMuteOrigin();
    }

    public final void C() {
        A().toggleLyrics(false);
    }

    public final void D() {
        m2.j("MicroMsg.EditAddMusicPlugin", "pauseMusic", null);
        this.f335319p.a();
        Iterator it = this.f335327x.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
    }

    public final void E(Integer num, Integer num2, String str, int i16) throws Resources.NotFoundException {
        IAudioPanelView.resetStyle$default(A(), num, num2, str, Integer.valueOf(R.drawable.f38886b40), null, Integer.valueOf(R.raw.popvideo_post_selected_origin), null, null, null, null, null, null, null, true, 8144, null);
        if (i16 != -1) {
            this.f335315i.setImageDrawable(this.f335312f.getContext().getResources().getDrawable(i16));
        }
    }

    public final void F() {
        this.f335319p.f(0L);
        Iterator it = this.f335327x.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
    }

    public final void G() {
        StringBuilder sb6 = new StringBuilder("resumeMusic soundTrackType=");
        AudioCacheInfo audioCacheInfo = this.f335321r;
        sb6.append(audioCacheInfo != null ? Integer.valueOf(audioCacheInfo.f146504p) : null);
        m2.j("MicroMsg.EditAddMusicPlugin", sb6.toString(), null);
        if (this.f335321r == null) {
            return;
        }
        this.f335319p.e();
        Iterator it = this.f335327x.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
    }

    public final void H(long j16) {
        this.f335319p.f(j16);
        Iterator it = this.f335327x.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
    }

    public final void I(String editId) {
        kotlin.jvm.internal.o.g(editId, "editId");
        Bundle bundle = (Bundle) ((oh5.n) this.f335322s.f221643g).getValue();
        if (bundle != null) {
            bundle.putString("KEY_EDIT_ID", editId);
        }
    }

    public final void J(List audioList) {
        kotlin.jvm.internal.o.g(audioList, "audioList");
        A().setLocalAudioList(audioList);
    }

    public final void L() {
        if (!A().isShow()) {
            gb4.b.f237161a.f(25496, (Bundle) ((oh5.n) this.f335322s.f221643g).getValue());
        }
        A().setShow(true);
    }

    public final void M(String str) {
        if (this.f335313g) {
            TextView textView = this.f335318o;
            ViewGroup viewGroup = this.f335312f;
            if (textView == null) {
                View viewFindViewById = viewGroup.findViewById(R.id.f42413k03);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new j(this));
                }
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "updateMusicTipsBar", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "updateMusicTipsBar", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                this.f335318o = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.jzj) : null;
            }
            if (kotlin.jvm.internal.o.b(str, "")) {
                str = is4.a.r(viewGroup.getContext(), R.string.lfc);
            }
            TextView textView2 = this.f335318o;
            if (textView2 != null) {
                textView2.setText(str);
            }
            TextView textView3 = this.f335318o;
            if (textView3 != null) {
                textView3.requestFocus();
            }
        }
    }

    @Override // tb4.a0
    public void c(long j16) {
    }

    @Override // tb4.b0
    public void d(com.tencent.mm.plugin.vlog.model.h1 h1Var, long j16, boolean z16) {
    }

    @Override // tb4.a0
    public void h(tb4.c0 c0Var) {
    }

    @Override // tb4.c0
    public void i(long j16, Object obj) {
        H(j16);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (A().onBackPress()) {
            return true;
        }
        A().reset();
        ii3.u uVar = ii3.v.f270414h;
        ii3.v vVar = ii3.v.f270415i;
        if (vVar == null) {
            return false;
        }
        vVar.a();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f335325v) {
            this.f335328y = this.f335320q.getVisibility() == 0;
            View view2 = this.f335320q;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            L();
            yi3.h hVar = yi3.h.f437076a;
            yi3.h.c(hVar, "KEY_CLICK_MUSIC_COUNT_INT", 0, 2, null);
            hVar.b(6);
            hVar.d(5);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onDetach() {
        onPause();
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // ki3.r2
    public void onPause() {
        m2.j("MicroMsg.EditAddMusicPlugin", "pauseAudio", null);
        D();
    }

    @Override // ki3.r2
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
    }

    @Override // ki3.r2
    public void onResume() {
        if (this.f335324u || !A().getWithMusic()) {
            return;
        }
        G();
    }

    @Override // tb4.c0
    public void pause() {
    }

    @Override // ki3.r2
    public void release() {
        reset();
        this.f335321r = null;
        this.f335319p.d();
        A().destroy();
    }

    @Override // ki3.r2
    public void reset() {
        this.f335315i.setVisibility(8);
        this.f335321r = null;
        ti3.h hVar = this.f335319p;
        m2.j(hVar.f364782b, "reset music", null);
        y64.v vVar = hVar.f364783c;
        if (vVar != null) {
            vVar.stop();
        }
        y64.v vVar2 = hVar.f364783c;
        if (vVar2 != null) {
            vVar2.recycle();
        }
        hVar.f364783c = null;
    }

    @Override // tb4.c0
    public void resume() {
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f335323t) {
            View view = this.f335316m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void z() {
        ei3.k kVar = this.f335322s;
        if (kVar.f221642f == ei3.v.f221696d && kVar.f221641e) {
            L();
        }
    }
}
