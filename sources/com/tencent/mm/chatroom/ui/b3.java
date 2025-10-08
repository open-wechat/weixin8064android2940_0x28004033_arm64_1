package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes7.dex */
public class b3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f61111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f61112e;

    public b3(d3 d3Var, y2 y2Var) {
        this.f61112e = d3Var;
        this.f61111d = y2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x2 x2Var = this.f61112e.f61189h;
        if (x2Var != null) {
            int adapterPosition = this.f61111d.getAdapterPosition();
            o2 o2Var = (o2) x2Var;
            o2Var.getClass();
            Object tag = view.getTag();
            if (tag instanceof GroupToolItem) {
                boolean zBooleanValue = ((Boolean) ((ViewGroup) view.getParent()).getTag()).booleanValue();
                GroupToolItem groupToolItem = (GroupToolItem) tag;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "iRecentUseToolsCallback click stick:%s", Boolean.valueOf(zBooleanValue));
                GroupToolsManagereUI groupToolsManagereUI = o2Var.f61429a;
                if (zBooleanValue) {
                    groupToolItem.f60758f = kc.c();
                    groupToolsManagereUI.f60835q.f346926t.remove(groupToolItem);
                    groupToolsManagereUI.f60836r.addFirst(groupToolItem);
                    groupToolsManagereUI.f60831m.notifyItemRemoved(adapterPosition);
                    groupToolsManagereUI.f60834p.notifyItemInserted(0);
                } else if (groupToolsManagereUI.f60835q.E0()) {
                    tw4.e1.D(groupToolsManagereUI, groupToolsManagereUI.getString(R.string.f46806az1), "", groupToolsManagereUI.getString(R.string.f46425vi), false, null);
                } else {
                    groupToolsManagereUI.f60835q.f346926t.addLast(groupToolItem);
                    groupToolsManagereUI.f60836r.remove(groupToolItem);
                    groupToolsManagereUI.f60831m.notifyItemInserted(groupToolsManagereUI.f60835q.f346926t.size() - 1);
                    groupToolsManagereUI.f60834p.notifyItemRemoved(adapterPosition);
                }
                if (zBooleanValue && !groupToolsManagereUI.f60835q.E0()) {
                    d3 d3Var = groupToolsManagereUI.f60834p;
                    d3Var.f61187f = true;
                    d3Var.notifyDataSetChanged();
                } else if (!zBooleanValue && groupToolsManagereUI.f60835q.E0()) {
                    d3 d3Var2 = groupToolsManagereUI.f60834p;
                    d3Var2.f61187f = false;
                    d3Var2.notifyDataSetChanged();
                }
                groupToolsManagereUI.f60838t = true;
                groupToolsManagereUI.L6();
                groupToolsManagereUI.M6();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "iRecentUseToolsCallback click", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
