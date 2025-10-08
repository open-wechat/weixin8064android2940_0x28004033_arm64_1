package op1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import vz1.o1;

/* loaded from: classes13.dex */
public class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f321332d;

    public x(y yVar) {
        this.f321332d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorVideoItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f321332d;
        EditorUI editorUI = (EditorUI) yVar.f321291d.f385362b;
        editorUI.getClass();
        yp1.q qVar = editorUI.f91079h;
        if (qVar != null) {
            qVar.d(null);
        }
        ImageView imageView = yVar.f321304f;
        Context context = imageView.getContext();
        qp1.m mVar = (qp1.m) yVar.f321303e;
        if (x8.K0(mVar.f338715r)) {
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorVideoItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!w6.k(mVar.f338715r)) {
            com.tencent.mm.plugin.component.editor.f fVar = com.tencent.mm.plugin.component.editor.f.f91130d;
            v vVar = new v(this, mVar, context);
            yVar.B = vVar;
            fVar.b(vVar);
            yVar.C = r3.g(imageView.getContext(), context.getString(R.string.td), true, 3, new w(this));
            fVar.c(new com.tencent.mm.plugin.component.editor.c(mVar.f338710m, false, com.tencent.mm.plugin.component.editor.a.TYPE_FILE, -1));
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorVideoItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_detail_info_id", 0);
        intent.putExtra("key_detail_fav_path", mVar.f338715r);
        intent.putExtra("key_detail_fav_thumb_path", mVar.f338732s);
        intent.putExtra("key_detail_fav_video_duration", mVar.f338733t);
        intent.putExtra("key_detail_data_id", mVar.f338697a);
        intent.putExtra("key_detail_statExtStr", "");
        intent.putExtra("key_detail_fav_video_show_download_status", false);
        o1.D0((Activity) imageView.getContext(), ".ui.detail.FavoriteVideoPlayUI", intent, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorVideoItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
