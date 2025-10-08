package com.tencent.mm.plugin.taskbar.ui;

import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class w1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final i44.j0 f162835d = new v1(this);

    /* renamed from: e */
    public final /* synthetic */ TaskBarView f162836e;

    public w1(TaskBarView taskBarView) {
        this.f162836e = taskBarView;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f162836e.Y1.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return ((Integer) this.f162836e.Y1.get(i16)).intValue();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        TaskBarView taskBarView = this.f162836e;
        if (i16 >= 0) {
            ArrayList arrayList = taskBarView.Y1;
            if (i16 < arrayList.size()) {
                return ((Integer) arrayList.get(i16)).intValue();
            }
        } else {
            int i17 = TaskBarView.W2;
            taskBarView.getClass();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.h3 onCreateViewHolder(android.view.ViewGroup r10, int r11) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            i44.j0 r10 = r9.f162835d
            java.lang.String r0 = "context"
            com.tencent.mm.plugin.taskbar.ui.TaskBarView r7 = r9.f162836e
            switch(r11) {
                case 1: goto L87;
                case 2: goto L69;
                case 3: goto L59;
                case 4: goto L46;
                case 5: goto L37;
                case 6: goto L23;
                case 7: goto Lc;
                case 8: goto L23;
                default: goto L9;
            }
        L9:
            r10 = 0
            goto Lb9
        Lc:
            i44.m r0 = new i44.m
            android.content.Context r1 = r7.getContext()
            r0.<init>(r1, r7, r11)
            r7.f162624g2 = r0
            r0.setWeAppCallback(r10)
            c44.a r10 = new c44.a
            i44.m r0 = r7.f162624g2
            r10.<init>(r0)
            goto La4
        L23:
            f44.j r10 = new f44.j
            android.content.Context r0 = r7.getContext()
            r10.<init>(r0, r7, r11)
            r7.f162626i2 = r10
            c44.a r10 = new c44.a
            f44.j r0 = r7.f162626i2
            r10.<init>(r0)
            goto La4
        L37:
            i44.q r10 = new i44.q
            android.content.Context r0 = r7.getContext()
            r10.<init>(r0, r7, r11)
            c44.a r0 = new c44.a
            r0.<init>(r10)
            goto L67
        L46:
            g44.e r10 = new g44.e
            android.content.Context r0 = r7.getContext()
            r10.<init>(r0, r7, r11)
            r7.f162625h2 = r10
            c44.a r10 = new c44.a
            g44.e r0 = r7.f162625h2
            r10.<init>(r0)
            goto La4
        L59:
            c44.i r10 = new c44.i
            android.content.Context r0 = r7.getContext()
            r10.<init>(r0, r7, r11)
            c44.a r0 = new c44.a
            r0.<init>(r10)
        L67:
            r10 = r0
            goto La4
        L69:
            i44.o r8 = new i44.o
            android.content.Context r2 = r7.getContext()
            kotlin.jvm.internal.o.g(r2, r0)
            r5 = 0
            r6 = 0
            r1 = r8
            r3 = r7
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r7.f162623f2 = r8
            r8.setWeAppCallback(r10)
            c44.a r10 = new c44.a
            i44.o r0 = r7.f162623f2
            r10.<init>(r0)
            goto La4
        L87:
            i44.n0 r8 = new i44.n0
            android.content.Context r2 = r7.getContext()
            kotlin.jvm.internal.o.g(r2, r0)
            r5 = 0
            r6 = 0
            r1 = r8
            r3 = r7
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r7.f162622e2 = r8
            r8.setWeAppCallback(r10)
            c44.a r10 = new c44.a
            i44.n0 r0 = r7.f162622e2
            r10.<init>(r0)
        La4:
            com.tencent.mm.plugin.taskbar.ui.o2 r0 = r7.W1
            c44.k r11 = r0.a(r11)
            if (r11 == 0) goto Lb9
            android.view.View r0 = r10.itemView
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.mm.plugin.taskbar.ui.section.TaskBarSectionBaseView"
            kotlin.jvm.internal.o.e(r0, r1)
            c44.h r0 = (c44.h) r0
            r0.setViewModel(r11)
        Lb9:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.w1.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.h3");
    }

    public final String v(List list) {
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            td1.n0 n0Var = (td1.n0) it.next();
            if (n0Var.f363664a != null) {
                str = str + n0Var.f363664a.f71958h + " ";
            } else {
                str = str + "info null ";
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x005d  */
    @Override // androidx.recyclerview.widget.c2
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(c44.a r6, int r7) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.w1.onBindViewHolder(c44.a, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        c44.a aVar = (c44.a) h3Var;
        if (list.size() == 0) {
            onBindViewHolder(aVar, i16);
        }
    }
}
