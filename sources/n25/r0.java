package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import hl.t0;

/* loaded from: classes7.dex */
public final class r0 implements yw0.n {

    /* renamed from: a */
    public t0 f308513a;

    /* renamed from: b */
    public lz4.c f308514b;

    @Override // yw0.n
    public View a(Context context) throws Exception {
        kotlin.jvm.internal.o.g(context, "context");
        t0 t0Var = this.f308513a;
        View view = t0Var != null ? t0Var.f262958a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e91, (ViewGroup) null);
        this.f308513a = new t0(viewInflate);
        c(null, this.f308514b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) throws Exception {
        lz4.c cVar = (lz4.c) pVar;
        lz4.c cVar2 = this.f308514b;
        this.f308514b = cVar;
        c(cVar2, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(lz4.c r10, lz4.c r11) throws java.lang.Exception {
        /*
            r9 = this;
            hl.t0 r10 = r9.f308513a
            if (r11 == 0) goto L94
            if (r10 == 0) goto L94
            qn4.c r0 = r11.k()
            if (r0 == 0) goto L94
            bn4.b r0 = r0.m()
            if (r0 != 0) goto L14
            goto L94
        L14:
            android.view.View r1 = r10.f262958a
            android.content.Context r2 = r1.getContext()
            sn0.f0 r3 = sn0.g0.U0
            int r4 = r11.f25376d
            int r5 = r4 + 1
            java.lang.String r5 = r11.getString(r5)
            r6 = 0
            int r4 = r4 + r6
            long r7 = r11.getLong(r4)
            com.tencent.mm.storage.i8 r3 = r3.n(r5, r7)
            java.lang.String r4 = r11.getThumbPath()
            r5 = 0
            r7 = 1
            if (r4 == 0) goto L43
            int r8 = r4.length()
            if (r8 <= 0) goto L3d
            r6 = r7
        L3d:
            if (r6 == 0) goto L40
            goto L41
        L40:
            r4 = r5
        L41:
            if (r4 != 0) goto L62
        L43:
            java.lang.Class<d30.c0> r4 = d30.c0.class
            bv4.m r4 = bv4.n0.c(r4)
            d30.c0 r4 = (d30.c0) r4
            c30.i r4 = (c30.i) r4
            r4.getClass()
            com.tencent.mm.modelimage.o0 r4 = com.tencent.mm.modelimage.c2.ya()
            if (r3 == 0) goto L5a
            java.lang.String r5 = r3.I0()
        L5a:
            if (r5 != 0) goto L5e
            java.lang.String r5 = ""
        L5e:
            java.lang.String r4 = r4.p3(r3, r5, r7)
        L62:
            kotlin.jvm.internal.o.d(r2)
            com.tencent.mm.plugin.ting.widget.MusicView r5 = new com.tencent.mm.plugin.ting.widget.MusicView
            r5.<init>(r2)
            wq4.th4 r0 = xp4.e4.a(r4, r0)
            r5.c(r0)
            android.widget.FrameLayout r0 = r10.f262959b
            if (r0 != 0) goto L80
            r0 = 2131301461(0x7f091455, float:1.822098E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r10.f262959b = r0
        L80:
            android.widget.FrameLayout r10 = r10.f262959b
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r2 = -1
            r0.<init>(r2, r2)
            r10.addView(r5, r0)
            n25.q0 r10 = new n25.q0
            r10.<init>(r11, r3)
            r1.setOnClickListener(r10)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n25.r0.c(lz4.c, lz4.c):void");
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308514b;
    }
}
