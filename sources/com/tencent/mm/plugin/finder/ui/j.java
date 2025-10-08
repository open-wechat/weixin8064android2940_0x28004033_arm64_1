package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f121707d;

    public j(FinderActivityDescUI finderActivityDescUI) {
        this.f121707d = finderActivityDescUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        LinkedList<FinderJumpInfo> list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderActivityDescUI finderActivityDescUI = this.f121707d;
        if (finderActivityDescUI.C != 0) {
            finderActivityDescUI.getIntent().putExtra("key_activity_end_time", finderActivityDescUI.C);
        }
        sw0 sw0Var = finderActivityDescUI.I;
        if (sw0Var != null && (list = sw0Var.getList(22)) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (FinderJumpInfo finderJumpInfo : list) {
                if (finderJumpInfo != null) {
                    arrayList2.add(finderJumpInfo.toByteArray());
                }
            }
            finderActivityDescUI.getIntent().putExtra("key_activity_jump_info_list", arrayList2);
        }
        sw0 sw0Var2 = finderActivityDescUI.I;
        if (sw0Var2 != null && (string = sw0Var2.getString(23)) != null) {
            finderActivityDescUI.getIntent().putExtra("key_activity_post_wording", string);
        }
        fk2.x2 x2Var = fk2.x2.f230686a;
        AppCompatActivity context = finderActivityDescUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        x2Var.a("5", np2.c.e(context), new JSONObject().put("vst_id", finderActivityDescUI.f120797x0));
        finderActivityDescUI.setResult(-1, finderActivityDescUI.getIntent());
        finderActivityDescUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
