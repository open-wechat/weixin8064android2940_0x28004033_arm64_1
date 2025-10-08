package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.dw3;
import wq4.ew3;

/* loaded from: classes10.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorStickerView f224163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(EditorStickerView editorStickerView) {
        super(0);
        this.f224163d = editorStickerView;
    }

    @Override // di5.a
    public Object invoke() {
        EditorStickerView editorStickerView = this.f224163d;
        ou4.d dVarV = editorStickerView.f93127g.v(editorStickerView.f93128h);
        if (dVarV != null) {
            yu1.l lVar = yu1.r.f439752p;
            dw3 dw3Var = dVarV.f322550a;
            if (lVar.a(dw3Var)) {
                qu4.e eVar = qu4.e.f340413a;
                ew3 ew3Var = qu4.e.f340418f;
                LinkedList lensInfoList = ew3Var.f398555d;
                kotlin.jvm.internal.o.f(lensInfoList, "lensInfoList");
                Iterator it = lensInfoList.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(((dw3) it.next()).f397704d, dw3Var.f397704d)) {
                        break;
                    }
                    i16++;
                }
                LinkedList linkedList = ew3Var.f398555d;
                if (i16 >= 0 && i16 < linkedList.size()) {
                    linkedList.remove(i16);
                }
                linkedList.add(0, dw3Var);
                if (linkedList.size() > 4) {
                    linkedList.remove(linkedList.size() - 1);
                }
                eVar.b();
            }
        }
        return oh5.f0.f319900a;
    }
}
