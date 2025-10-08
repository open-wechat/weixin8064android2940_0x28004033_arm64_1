package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class j0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f91153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f91154e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f91155f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91156g;

    public j0(EditorImageUI editorImageUI, List list, n0 n0Var, List list2) {
        this.f91156g = editorImageUI;
        this.f91153d = list;
        this.f91154e = n0Var;
        this.f91155f = list2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        EditorImageUI editorImageUI = this.f91156g;
        editorImageUI.f91064o.o(null);
        g4Var.clear();
        g4Var.setHeaderTitle("");
        int i16 = 0;
        while (true) {
            List list = this.f91153d;
            if (i16 >= list.size()) {
                return;
            }
            if (((Integer) list.get(i16)).intValue() == 3) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = editorImageUI.f91064o;
                editorImageUI.getClass();
                n0 n0Var = this.f91154e;
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = n0Var.f91191a;
                i6 i6Var = i6.f181266a;
                int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                int iC = i6Var.c(recogQBarOfImageFileResultEvent);
                String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                l0 l0Var = new l0(editorImageUI, recogQBarOfImageFileResultEvent, strD, iB, iC);
                if (!n0Var.f91192b) {
                    n0Var.f91192b = true;
                    ((ScanCodeSheetItemLogic) editorImageUI.f91069t).h(iB, strD);
                }
                i1Var.o(((ScanCodeSheetItemLogic) editorImageUI.f91069t).b(l0Var, iB, strD, 5));
            } else {
                g4Var.f(((Integer) list.get(i16)).intValue(), (CharSequence) this.f91155f.get(i16));
            }
            i16++;
        }
    }
}
