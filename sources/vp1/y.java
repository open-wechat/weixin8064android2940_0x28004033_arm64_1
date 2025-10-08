package vp1;

import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class y implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f385358d;

    public y(z zVar) {
        this.f385358d = zVar;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        boolean zW;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 67) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        if (d.q().B() == 0) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        z zVar = this.f385358d;
        WXRTEditText wXRTEditTextB = zVar.b();
        if (wXRTEditTextB == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        int recyclerItemPosition = wXRTEditTextB.getRecyclerItemPosition();
        m2.j("MicroMsg.WXRTManager", "current focus pos: %d", Integer.valueOf(recyclerItemPosition));
        qp1.a aVarL = d.q().l(recyclerItemPosition);
        if (aVarL == null) {
            m2.s("MicroMsg.WXRTManager", "get current item is null %d", Integer.valueOf(recyclerItemPosition));
            ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        int i17 = recyclerItemPosition - 1;
        qp1.a aVarL2 = d.q().l(i17);
        if (aVarL2 == null) {
            m2.j("MicroMsg.WXRTManager", "get preItem is null %d", Integer.valueOf(recyclerItemPosition));
            if (wXRTEditTextB.getEditTextType() == 0 && !z.a(zVar, wXRTEditTextB, recyclerItemPosition)) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return false;
            }
        }
        int editTextType = wXRTEditTextB.getEditTextType();
        if (editTextType == 0) {
            m2.j("MicroMsg.WXRTManager", "Handle Editor Type EDITTEXT", null);
            if (!z.a(zVar, wXRTEditTextB, recyclerItemPosition)) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return false;
            }
            String strU = wXRTEditTextB.u(w.f385354b);
            d.q().i();
            if (aVarL2.b() == 1) {
                zW = d.q().w(recyclerItemPosition, true);
                qp1.l lVar = (qp1.l) aVarL2;
                int length = lVar.f338702f.getText().toString().length();
                lVar.f338724s += strU;
                lVar.f338699c = length;
                lVar.f338698b = true;
                lVar.f338703g = false;
            } else {
                zW = x8.K0(strU) ? d.q().w(recyclerItemPosition, true) : false;
                aVarL2.f338701e.setSelection(0);
                aVarL2.f338698b = true;
                aVarL2.f338703g = false;
            }
            if (zW) {
                EditorUI editorUI = (EditorUI) zVar.f385362b;
                editorUI.getClass();
                editorUI.f3(i17, 0L);
            } else {
                EditorUI editorUI2 = (EditorUI) zVar.f385362b;
                editorUI2.getClass();
                editorUI2.W6(i17, 2);
            }
        } else if (editTextType == 1) {
            m2.j("MicroMsg.WXRTManager", "Handle Editor Type PREBUTTON", null);
            if (aVarL2 == null) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return false;
            }
            d.q().i();
            if (aVarL2.b() == 1) {
                qp1.l lVar2 = (qp1.l) aVarL2;
                if (x8.K0(lVar2.f338724s)) {
                    aVarL.f338700d.setSelection(0);
                    aVarL.f338698b = true;
                    aVarL.f338703g = true;
                    d.q().w(i17, true);
                    ie0.a.i(true, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                    return true;
                }
                if (lVar2.f338724s.endsWith("<br/>")) {
                    lVar2.f338724s = lVar2.f338724s.substring(0, r4.length() - 5);
                    lVar2.f338699c = -1;
                    lVar2.f338698b = true;
                    lVar2.f338703g = false;
                } else {
                    lVar2.f338699c = -1;
                    lVar2.f338698b = true;
                    lVar2.f338703g = false;
                }
            } else {
                aVarL2.f338701e.setSelection(0);
                aVarL2.f338698b = true;
                aVarL2.f338703g = false;
            }
            EditorUI editorUI3 = (EditorUI) zVar.f385362b;
            editorUI3.getClass();
            editorUI3.W6(i17, 2);
        } else if (editTextType == 2) {
            m2.j("MicroMsg.WXRTManager", "Handle Editor Type NEXTBTTTON", null);
            if (aVarL.b() == 4 && ((qp1.n) aVarL).f338735w.booleanValue()) {
                m2.j("MicroMsg.WXRTManager", "Current Item is Voice and Recording", null);
                ie0.a.i(false, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return false;
            }
            if (!aVarL.f338704h && aVarL.b() != -1) {
                d.q().z(recyclerItemPosition, true, true);
                ie0.a.i(true, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
                return true;
            }
            d.q().i();
            d.q().w(recyclerItemPosition, false);
            EditorUI editorUI4 = (EditorUI) zVar.f385362b;
            editorUI4.getClass();
            editorUI4.y1(recyclerItemPosition);
            qp1.l lVar3 = new qp1.l();
            lVar3.f338698b = true;
            lVar3.f338703g = false;
            lVar3.f338724s = "";
            lVar3.f338699c = 0;
            d.q().a(recyclerItemPosition, lVar3, true);
            d.q().d(i17, recyclerItemPosition + 1, true);
            RecyclerView recyclerView = ((EditorUI) zVar.f385362b).f91076e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(recyclerItemPosition));
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", "Undefined", "scrollToPosition", "(I)V");
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/component/editor/model/nativenote/manager/WXRTManager$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return true;
    }
}
