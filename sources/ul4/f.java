package ul4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.i0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes13.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f374086d;

    public f(u uVar) {
        this.f374086d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("NoteSelectManager", "delete", null);
        boolean z16 = u.M;
        u uVar = this.f374086d;
        if (!z16 || !uVar.f374104a) {
            m2.e("NoteSelectManager", "delete: not init or not editable", null);
            uVar.p();
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            if (u.a(uVar)) {
                sl4.a aVar = uVar.f374125v;
                if (aVar != null) {
                    ((NoteEditorUI) aVar).k7();
                }
                ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            sl4.a aVar2 = uVar.f374125v;
            if (aVar2 != null) {
                NoteEditorUI noteEditorUI = (NoteEditorUI) aVar2;
                e1.z(noteEditorUI, noteEditorUI.getString(R.string.h_p), "", noteEditorUI.getString(R.string.h_o), noteEditorUI.getString(R.string.h_n), new i0(noteEditorUI), null);
            } else {
                uVar.d();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
