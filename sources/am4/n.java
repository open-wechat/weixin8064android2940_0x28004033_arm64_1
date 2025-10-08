package am4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f4504d;

    public n(t tVar) {
        this.f4504d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f4504d;
        if (tVar.f4522e.get() != null) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) ((j) tVar.f4522e.get());
            noteEditorUI.getClass();
            m2.j("MicroMsg.Note.NoteEditorUI", "onClickTakePhotoBtn", null);
            noteEditorUI.C1.B(-1, false, true);
            RecordConfigProvider recordConfigProviderG = RecordConfigProvider.g(4);
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            Map map = uICustomParam.f61692h;
            Boolean bool = Boolean.TRUE;
            HashMap map2 = (HashMap) map;
            map2.put("plugin_filter", bool);
            map2.put("plugin_poi", bool);
            map2.put("plugin_tip", bool);
            map2.put("plugin_menu", bool);
            recordConfigProviderG.f146463o = uICustomParam;
            gi3.i.f247264a.c(noteEditorUI, 4098, R.anim.f34723e0, R.anim.f34724e1, recordConfigProviderG);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
