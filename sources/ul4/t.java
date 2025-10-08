package ul4;

import android.text.Spanned;
import android.view.View;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f374102d;

    public t(u uVar) {
        this.f374102d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int length;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("NoteSelectManager", "select all", null);
        u uVar = this.f374102d;
        uVar.p();
        if (!u.M) {
            m2.e("NoteSelectManager", "select all: not init", null);
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iO = ((NoteEditorUI) uVar.f374125v).C1.o();
        int iQ = ((NoteEditorUI) uVar.f374125v).C1.q();
        pl4.c cVarL = ((NoteEditorUI) uVar.f374125v).C1.l(iO);
        pl4.c cVarL2 = ((NoteEditorUI) uVar.f374125v).C1.l(iQ);
        if (cVarL == null || cVarL2 == null) {
            m2.e("NoteSelectManager", "select all: item is null", null);
            uVar.s();
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (cVarL2.c() == 1) {
            Spanned spannedA = rl4.a.a(((pl4.i) cVarL2).f328407s);
            if (spannedA == null) {
                m2.e("NoteSelectManager", "select all: spanned is null", null);
                uVar.s();
                ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            length = spannedA.length();
        } else {
            length = 1;
        }
        uVar.b();
        uVar.y(iO, 0, iQ, length);
        uVar.n();
        uVar.p();
        uVar.I(true, 300L);
        uVar.A(false);
        uVar.A.postDelayed(new m(uVar, false), 50L);
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
