package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class z1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f146395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f146396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f146397f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146398g;

    public z1(RecordMsgImageUI recordMsgImageUI, List list, f2 f2Var, List list2) {
        this.f146398g = recordMsgImageUI;
        this.f146395d = list;
        this.f146396e = f2Var;
        this.f146397f = list2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        RecordMsgImageUI recordMsgImageUI = this.f146398g;
        recordMsgImageUI.f146100s.o(null);
        g4Var.clear();
        g4Var.setHeaderTitle("");
        int i16 = 0;
        while (true) {
            List list = this.f146395d;
            if (i16 >= list.size()) {
                return;
            }
            if (((Integer) list.get(i16)).intValue() == 3) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = recordMsgImageUI.f146100s;
                recordMsgImageUI.getClass();
                f2 f2Var = this.f146396e;
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = f2Var.f146165a;
                i6 i6Var = i6.f181266a;
                int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                int iC = i6Var.c(recogQBarOfImageFileResultEvent);
                String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                c2 c2Var = new c2(recordMsgImageUI, recogQBarOfImageFileResultEvent, strD, iB, iC);
                if (!f2Var.f146166b) {
                    f2Var.f146166b = true;
                    ((ScanCodeSheetItemLogic) recordMsgImageUI.f146105x).h(iB, strD);
                }
                i1Var.o(((ScanCodeSheetItemLogic) recordMsgImageUI.f146105x).b(c2Var, iB, strD, 5));
            } else {
                g4Var.f(((Integer) list.get(i16)).intValue(), (CharSequence) this.f146397f.get(i16));
            }
            i16++;
        }
    }
}
