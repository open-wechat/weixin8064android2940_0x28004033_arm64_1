package xq0;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.SoundTrackPanel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class q2 implements x {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f426639d;

    /* renamed from: e, reason: collision with root package name */
    public final r1 f426640e;

    /* renamed from: f, reason: collision with root package name */
    public final z f426641f;

    /* renamed from: g, reason: collision with root package name */
    public final jr0.z7 f426642g;

    /* renamed from: h, reason: collision with root package name */
    public final hr0.g1 f426643h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f426644i;

    /* renamed from: m, reason: collision with root package name */
    public int f426645m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f426646n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f426647o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f426648p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f426649q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f426650r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f426651s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f426652t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f426653u;

    /* renamed from: v, reason: collision with root package name */
    public SoundTrackPanel f426654v;

    /* renamed from: w, reason: collision with root package name */
    public RecordConfigProvider f426655w;

    public q2(ViewGroup parent, r1 micMutePlugin, z controller, jr0.z7 templateCorePlugin, hr0.g1 subtitlePlugin) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(micMutePlugin, "micMutePlugin");
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(templateCorePlugin, "templateCorePlugin");
        kotlin.jvm.internal.o.g(subtitlePlugin, "subtitlePlugin");
        this.f426639d = parent;
        this.f426640e = micMutePlugin;
        this.f426641f = controller;
        this.f426642g = templateCorePlugin;
        this.f426643h = subtitlePlugin;
        this.f426646n = oh5.h.a(new k2(this));
        this.f426647o = oh5.h.a(new i2(this));
        this.f426648p = oh5.h.a(new o2(this));
        this.f426649q = oh5.h.a(new h2(this));
        this.f426650r = oh5.h.a(new p2(this));
        oh5.g gVarA = oh5.h.a(new z1(this));
        this.f426651s = gVarA;
        this.f426652t = oh5.h.a(new g2(this));
        this.f426653u = oh5.h.a(new j2(this));
        b().setSelected(true);
        d().setOnClickListener(new x1(this));
        Object value = ((oh5.n) gVarA).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((View) value).setOnClickListener(new y1(this));
    }

    public void a() {
        d().setEnabled(false);
        if (this.f426645m != 0) {
            return;
        }
        d().animate().cancel();
        d().animate().alpha(0.8f).setDuration(300L).start();
    }

    public final TextView b() {
        Object value = this.f426647o.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final s3 c() {
        return (s3) ((oh5.n) this.f426653u).getValue();
    }

    public final View d() {
        Object value = this.f426646n.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void e(boolean z16) {
        if (this.f426644i == z16) {
            return;
        }
        this.f426644i = z16;
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u uVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u) c().f426697a.e().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.class);
        if (uVar != null) {
            uVar.r(z16);
        }
        oh5.g gVar = this.f426652t;
        oh5.g gVar2 = this.f426649q;
        oh5.g gVar3 = this.f426651s;
        oh5.g gVar4 = this.f426650r;
        oh5.g gVar5 = this.f426648p;
        r1 r1Var = this.f426640e;
        if (z16) {
            r1Var.setVisibility(0);
            Object value = ((oh5.n) gVar5).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view = (View) value;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value2 = ((oh5.n) gVar4).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            View view2 = (View) value2;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value3 = ((oh5.n) gVar3).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            View view3 = (View) value3;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value4 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value4, "getValue(...)");
            ((WeImageView) value4).setVisibility(8);
            Object value5 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value5, "getValue(...)");
            View view4 = (View) value5;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        r1Var.setVisibility(8);
        Object value6 = ((oh5.n) gVar5).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        View view5 = (View) value6;
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value7 = ((oh5.n) gVar4).getValue();
        kotlin.jvm.internal.o.f(value7, "getValue(...)");
        View view6 = (View) value7;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value8 = ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(value8, "getValue(...)");
        View view7 = (View) value8;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value9 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value9, "getValue(...)");
        ((WeImageView) value9).setVisibility(0);
        Object value10 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value10, "getValue(...)");
        View view8 = (View) value10;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(0);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/mj_publisher/finder/shoot_composing/MusicEntranceV2Plugin", "onHaveMusicChanged", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void f(boolean z16) {
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.g gVarD;
        b().setText(is4.a.r(this.f426639d.getContext(), R.string.lng));
        b().requestFocus();
        e(false);
        if (!z16 || (gVarD = c().f426697a.e().d()) == null) {
            return;
        }
        gVarD.h(null, false);
    }

    @Override // ki3.r2
    public boolean onBackPress() throws Resources.NotFoundException {
        SoundTrackPanel soundTrackPanel = this.f426654v;
        if (soundTrackPanel != null && soundTrackPanel.d()) {
            return true;
        }
        s3 s3VarC = c();
        if (!s3VarC.f426699c || !s3VarC.f426699c) {
            return false;
        }
        s3VarC.f426697a.setShow(false);
        return true;
    }

    @Override // ki3.r2
    public void onPause() {
        s3 s3VarC = c();
        if (s3VarC.f426699c) {
            po0.c0.d(s3VarC.f426698b, false, null, 3, null);
        }
    }

    @Override // ki3.r2
    public void onResume() {
        s3 s3VarC = c();
        if (s3VarC.f426699c) {
            po0.c0 c0Var = s3VarC.f426698b;
            kotlinx.coroutines.l.d(c0Var.f329121a, null, null, new po0.x(c0Var, null), 3, null);
        }
    }

    @Override // ki3.r2
    public void release() {
        s3 s3VarC = c();
        s3VarC.getClass();
        zj3.n.f445315a.b(com.tencent.mm.plugin.vlog.model.i0.f165542e);
        s3VarC.f426698b.f();
        s3VarC.f426697a.destroy();
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f426655w = configProvider;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f426645m == i16) {
            return;
        }
        this.f426645m = i16;
        if (i16 == 0) {
            kw4.a.b(d(), 0.0f, 0L, null, 7, null);
        } else {
            kw4.a.c(d(), 0, 0L, null, 7, null);
        }
    }
}
