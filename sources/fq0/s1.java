package fq0;

import android.app.Activity;
import android.text.Editable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.maas.moviecomposing.segments.CaptionSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.widgets.MJEditText;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.List;
import js0.m7;
import js0.y4;
import rq0.k9;
import rq0.p5;

/* loaded from: classes6.dex */
public final class s1 extends zo0.c {
    public dq0.b E;
    public dq0.b F;
    public final oh5.g G;
    public pq0.b H;
    public String I;

    /* renamed from: J */
    public boolean f232791J;
    public boolean K;
    public final r3 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.G = oh5.h.a(new m1(this));
        this.I = "";
        this.L = r3.d(getContext(), js4.m.b(getContext(), R.string.lli), false, 0, null);
    }

    @Override // gq0.d0
    public void P0() {
        dq0.e eVar = (dq0.e) o4().f271982n.getValue();
        if (eVar == null) {
            return;
        }
        dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (dVar == null) {
            return;
        }
        iq0.r rVarO4 = o4();
        dq0.b bVar = this.B;
        rVarO4.l(dVar, bVar != null ? bVar.f215422c : null, true);
    }

    @Override // gq0.d0
    public void S0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // gq0.d0
    public void S2() {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new l1(this, null), 3, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new d1(getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0020  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U3(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r8) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.s1.U3(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel):void");
    }

    @Override // gq0.d0
    public void V() {
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() {
        String string;
        MJEditText editText;
        Editable text;
        if (this.H != null) {
            String string2 = (kotlin.jvm.internal.o.b(this.B, this.A) && kotlin.jvm.internal.o.b(this.E, this.F)) ? null : js4.m.a(getContext()).getString(R.string.m_q);
            if (string2 != null) {
                L3().l4(string2, (MJTime) G3().F.getValue());
            }
        }
        o4().t();
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var != null) {
            a0Var.J(nq0.d.f313321f.a(nq0.d.f313320e), null);
        }
        this.H = null;
        this.A = null;
        this.F = null;
        this.B = null;
        this.E = null;
        p5 p5VarE3 = E3();
        d1 d1Var = (d1) this.f65158w;
        if (d1Var == null || (editText = d1Var.getEditText()) == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        p5VarE3.T3(string);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void X3() {
        if (this.f232791J) {
            t4();
        }
        m7 m7Var = (m7) E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new y4(m7Var, null), 3, null);
    }

    @Override // gq0.d0
    public void Y0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        o4().v(data);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kq0.d panelLevel;
        if (((zp0.v0) ((oh5.n) this.G).getValue()).R3()) {
            return;
        }
        k9 k9VarJ3 = J3();
        d1 d1Var = (d1) this.f65158w;
        if (d1Var == null || (panelLevel = d1Var.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        k9.V3(k9VarJ3, panelLevel, null, 2, null);
    }

    @Override // zo0.i0
    public void e4() {
        l4("");
    }

    @Override // zo0.i0
    public String g4() {
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0044  */
    @Override // zo0.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i4(java.lang.CharSequence r11) {
        /*
            r10 = this;
            pq0.b r0 = r10.H
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r0 = ""
            if (r11 == 0) goto L12
            java.lang.String r11 = r11.toString()
            if (r11 != 0) goto L10
            goto L12
        L10:
            r2 = r11
            goto L13
        L12:
            r2 = r0
        L13:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r11 = r10.f65158w
            fq0.d1 r11 = (fq0.d1) r11
            r1 = 0
            r3 = 1
            if (r11 == 0) goto L29
            com.tencent.mm.mj_publisher.finder.widgets.MJEditText r11 = r11.getSecondEditText()
            if (r11 == 0) goto L29
            boolean r11 = r11.isFocused()
            if (r11 != r3) goto L29
            r11 = r3
            goto L2a
        L29:
            r11 = r1
        L2a:
            if (r11 == 0) goto L44
            int r11 = r2.length()
            if (r11 <= 0) goto L33
            goto L34
        L33:
            r3 = r1
        L34:
            if (r3 == 0) goto L44
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r11 = r10.f65158w
            fq0.d1 r11 = (fq0.d1) r11
            if (r11 == 0) goto L53
            android.widget.ImageView r11 = r11.getSecondDeleteBtn()
            r11.setVisibility(r1)
            goto L53
        L44:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r11 = r10.f65158w
            fq0.d1 r11 = (fq0.d1) r11
            if (r11 == 0) goto L53
            android.widget.ImageView r11 = r11.getSecondDeleteBtn()
            r1 = 8
            r11.setVisibility(r1)
        L53:
            com.tencent.maas.base.MJID r11 = r10.r4()
            if (r11 != 0) goto L5a
            goto Lb4
        L5a:
            rq0.pb r1 = r10.L3()
            r1.getClass()
            pq0.a0 r1 = r1.f348262w
            r9 = 0
            if (r1 != 0) goto L68
            r11 = r9
            goto L6c
        L68:
            pq0.b r11 = pq0.i0.c(r1, r11)
        L6c:
            if (r11 != 0) goto L6f
            goto Lb4
        L6f:
            java.lang.String r1 = r11.B()
            if (r1 != 0) goto L76
            goto Lb4
        L76:
            java.lang.CharSequence r3 = wk5.n0.q0(r2)
            java.lang.String r3 = r3.toString()
            boolean r0 = kotlin.jvm.internal.o.b(r3, r0)
            if (r0 == 0) goto L86
            java.lang.String r3 = " "
        L86:
            rq0.y8 r0 = r10.G3()
            com.tencent.maas.model.time.MJTime r0 = r0.Y3()
            r11.I(r3, r1, r0)
            dq0.b r1 = r10.E
            if (r1 == 0) goto La1
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 30
            r8 = 0
            dq0.b r11 = dq0.b.a(r1, r2, r3, r4, r5, r6, r7, r8)
            goto La2
        La1:
            r11 = r9
        La2:
            r10.E = r11
            kotlinx.coroutines.x0 r0 = r10.getMainScope()
            r1 = 0
            r2 = 0
            fq0.n1 r3 = new fq0.n1
            r3.<init>(r10, r9)
            r4 = 3
            r5 = 0
            kotlinx.coroutines.l.d(r0, r1, r2, r3, r4, r5)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.s1.i4(java.lang.CharSequence):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x003d  */
    @Override // zo0.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j4(java.lang.CharSequence r10) {
        /*
            r9 = this;
            pq0.b r0 = r9.H
            if (r0 != 0) goto L5
            return
        L5:
            if (r10 == 0) goto Ld
            java.lang.String r10 = r10.toString()
            if (r10 != 0) goto Lf
        Ld:
            java.lang.String r10 = ""
        Lf:
            r1 = r10
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r10 = r9.f65158w
            fq0.d1 r10 = (fq0.d1) r10
            r0 = 1
            r2 = 0
            if (r10 == 0) goto L26
            com.tencent.mm.mj_publisher.finder.widgets.MJEditText r10 = r10.getEditText()
            if (r10 == 0) goto L26
            boolean r10 = r10.isFocused()
            if (r10 != r0) goto L26
            r10 = r0
            goto L27
        L26:
            r10 = r2
        L27:
            if (r10 == 0) goto L3d
            int r10 = r1.length()
            if (r10 <= 0) goto L30
            goto L31
        L30:
            r0 = r2
        L31:
            if (r0 == 0) goto L3d
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r10 = r9.f65158w
            fq0.d1 r10 = (fq0.d1) r10
            if (r10 == 0) goto L46
            r10.Q()
            goto L46
        L3d:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r10 = r9.f65158w
            fq0.d1 r10 = (fq0.d1) r10
            if (r10 == 0) goto L46
            r10.J()
        L46:
            com.tencent.maas.base.MJID r10 = r9.r4()
            if (r10 != 0) goto L4d
            goto L91
        L4d:
            rq0.pb r0 = r9.L3()
            r0.getClass()
            pq0.a0 r0 = r0.f348262w
            r8 = 0
            if (r0 != 0) goto L5b
            r10 = r8
            goto L5f
        L5b:
            pq0.b r10 = pq0.i0.c(r0, r10)
        L5f:
            if (r10 == 0) goto L6e
            java.lang.String r0 = r9.I
            rq0.y8 r2 = r9.G3()
            com.tencent.maas.model.time.MJTime r2 = r2.Y3()
            r10.I(r1, r0, r2)
        L6e:
            dq0.b r0 = r9.B
            if (r0 == 0) goto L7e
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 30
            r7 = 0
            dq0.b r10 = dq0.b.a(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L7f
        L7e:
            r10 = r8
        L7f:
            r9.B = r10
            kotlinx.coroutines.x0 r0 = r9.getMainScope()
            r1 = 0
            r2 = 0
            fq0.p1 r3 = new fq0.p1
            r3.<init>(r9, r8)
            r4 = 3
            r5 = 0
            kotlinx.coroutines.l.d(r0, r1, r2, r3, r4, r5)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.s1.j4(java.lang.CharSequence):void");
    }

    @Override // gq0.d0
    public void n0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        o4().u(data);
    }

    @Override // zo0.c
    public bg.m n4() {
        return bg.m.Caption;
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        o4().s();
    }

    public final MJID r4() {
        d1 d1Var = (d1) this.f65158w;
        if (d1Var != null) {
            return (MJID) BaseComposingPanel.k(d1Var, "key_caption_segment_id", null, 2, null);
        }
        return null;
    }

    public final dq0.b s4(pq0.b bVar, CaptionItem captionItem) {
        String text = captionItem.getText();
        String str = text == null ? "" : text;
        CaptionSegment captionSegment = bVar.f329797p;
        captionSegment.getClass();
        Timeline timelineD = captionSegment.D();
        String strK0 = timelineD != null ? CaptionSegment.K0(captionSegment, timelineD) : "";
        CaptionSegment captionSegment2 = bVar.f329797p;
        captionSegment2.getClass();
        Timeline timelineD2 = captionSegment2.D();
        String strM0 = timelineD2 != null ? CaptionSegment.M0(captionSegment2, timelineD2) : "";
        captionSegment2.getClass();
        Timeline timelineD3 = captionSegment2.D();
        return new dq0.b(str, strK0, strM0, timelineD3 != null ? CaptionSegment.L0(captionSegment2, timelineD3) : "", bVar.f329810f.g0());
    }

    @Override // zo0.c, gq0.d0
    public void t(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f215429b != lo0.i.f298889h) {
            super.t(data);
            return;
        }
        Activity context = getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = js4.m.a(getContext()).getString(R.string.mbr);
        b4Var.c();
    }

    public final void t4() {
        dq0.b bVar;
        String str;
        String strM0;
        this.f232791J = false;
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var == null || (bVar = this.B) == null || (str = bVar.f215422c) == null) {
            return;
        }
        List list = a0Var.f329777g.f329860h;
        pq0.b bVar2 = (pq0.b) ph5.n0.Y(list, 0);
        if (bVar2 != null) {
            CaptionSegment captionSegment = bVar2.f329797p;
            captionSegment.getClass();
            Timeline timelineD = captionSegment.D();
            strM0 = timelineD != null ? CaptionSegment.M0(captionSegment, timelineD) : "";
        } else {
            strM0 = null;
        }
        if (kotlin.jvm.internal.o.b(strM0, str)) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((pq0.b) arrayList.get(i16)).F(str);
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new q1(this, null), 3, null);
    }
}
