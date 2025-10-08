package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class xo extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public final yo f193061s = new yo();

    /* renamed from: t, reason: collision with root package name */
    public final ko f193062t = new ko();

    /* renamed from: u, reason: collision with root package name */
    public final ap f193063u = new ap();

    /* renamed from: v, reason: collision with root package name */
    public final us f193064v = new us();

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View viewInflate = layoutInflater.inflate(R.layout.f44639w6, (ViewGroup) null);
        wo woVar = new wo(this);
        woVar.f192988c = viewInflate;
        woVar.timeTV = (TextView) viewInflate.findViewById(R.id.f40375br1);
        woVar.noMoreMsgTip = viewInflate.findViewById(R.id.bpw);
        woVar.f192989d = viewInflate.findViewById(R.id.bqp);
        woVar.f192990e = (TextView) viewInflate.findViewById(R.id.bqo);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewInflate.findViewById(R.id.bkl);
        woVar.f192987b = mMNeat7extView;
        mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(woVar.f192987b.getContext())));
        woVar.uploadingPB = (ProgressBar) viewInflate.findViewById(R.id.f43660ot2);
        viewInflate.setTag(woVar);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean X() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r10, nx4.c r11, com.tencent.mm.storage.i8 r12, java.lang.String r13) {
        /*
            r9 = this;
            int r0 = r12.getType()
            r1 = 10002(0x2712, float:1.4016E-41)
            com.tencent.mm.ui.chatting.viewitems.ap r2 = r9.f193063u
            if (r0 == r1) goto L2e
            int r0 = r12.getType()
            r1 = 268445458(0x10002712, float:2.5273648E-29)
            if (r0 != r1) goto L14
            goto L2e
        L14:
            int r0 = r12.getType()
            r1 = 570425393(0x22000031, float:1.7347336E-18)
            if (r0 != r1) goto L1f
            r0 = r2
            goto L30
        L1f:
            int r0 = r12.getType()
            r1 = 603979825(0x24000031, float:2.7755738E-17)
            if (r0 != r1) goto L2b
            com.tencent.mm.ui.chatting.viewitems.us r0 = r9.f193064v
            goto L30
        L2b:
            com.tencent.mm.ui.chatting.viewitems.yo r0 = r9.f193061s
            goto L30
        L2e:
            com.tencent.mm.ui.chatting.viewitems.ko r0 = r9.f193062t
        L30:
            java.lang.String r1 = r12.j()
            java.lang.String r3 = "tmpl_type_masssend_sys_tip"
            boolean r1 = r1.contains(r3)
            if (r1 != 0) goto L57
            boolean r1 = r12.U2()
            if (r1 != 0) goto L57
            java.lang.String r1 = r12.j()
            if (r1 == 0) goto L54
            java.lang.String r3 = "tmpl_type_auto_translation_sys_tip"
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto L54
            r1 = 1
            goto L55
        L54:
            r1 = 0
        L55:
            if (r1 == 0) goto L58
        L57:
            r0 = r2
        L58:
            r3 = r0
            r4 = r10
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r3.a(r4, r5, r6, r7, r8)
            r3.b(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.xo.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
