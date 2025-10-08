package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class j3 extends androidx.recyclerview.widget.h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final i3 f151689d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f151690e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f151691f;

    /* renamed from: g, reason: collision with root package name */
    public ho.k f151692g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(View itemView, i3 iRingtoneChooseCallback) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(iRingtoneChooseCallback, "iRingtoneChooseCallback");
        this.f151689d = iRingtoneChooseCallback;
        View viewFindViewById = itemView.findViewById(R.id.hjt);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f151690e = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.nh8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f151691f = (ImageView) viewFindViewById2;
        itemView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/RingtoneViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick ");
        ho.k kVar = this.f151692g;
        sb6.append(kVar != null ? Integer.valueOf(kVar.f263486a) : null);
        sb6.append(", ");
        ho.k kVar2 = this.f151692g;
        sb6.append(kVar2 != null ? kVar2.f263487b : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingMessageRingtoneUI", sb6.toString(), null);
        ho.k kVar3 = this.f151692g;
        i3 i3Var = this.f151689d;
        if (kVar3 != null) {
            i3Var.n6(kVar3);
        }
        i3Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/RingtoneViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
