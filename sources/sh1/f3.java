package sh1;

import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ph1.u f356217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356219f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f356220g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(ph1.u uVar, SelectContactUI selectContactUI, com.tencent.mm.ui.widget.dialog.r3 r3Var, String str) {
        super(0);
        this.f356217d = uVar;
        this.f356218e = selectContactUI;
        this.f356219f = r3Var;
        this.f356220g = str;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f356219f;
        SelectContactUI selectContactUI = this.f356218e;
        ph1.u uVar = this.f356217d;
        if (uVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectContactUI", "Fail to create adapter by class=" + this.f356220g, null);
            r3Var.dismiss();
            int[] iArr = SelectContactUI.f87428y;
            selectContactUI.L6();
        } else {
            RecyclerView recyclerView = selectContactUI.f87433i;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("contactRv");
                throw null;
            }
            recyclerView.setAdapter(uVar);
            TextView textView = selectContactUI.f87431g;
            if (textView == null) {
                kotlin.jvm.internal.o.o("sortTypeTv");
                throw null;
            }
            textView.setText(uVar.getSortTypeDescription());
            uVar.setOnMoreIconClicked(new l3(selectContactUI));
            ph1.k selectedListAdapter = uVar.getSelectedListAdapter();
            RecyclerView recyclerView2 = selectContactUI.f87434m;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("avatarRv");
                throw null;
            }
            recyclerView2.setAdapter(selectedListAdapter);
            selectedListAdapter.f327224d = new m3(selectContactUI);
            selectedListAdapter.f327225e = new n3(selectContactUI, uVar);
            TextView textView2 = selectContactUI.f87438q;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("selectAllTv");
                throw null;
            }
            textView2.setOnClickListener(new o3(uVar));
            Button button = selectContactUI.f87436o;
            if (button == null) {
                kotlin.jvm.internal.o.o("finishBtn");
                throw null;
            }
            button.setOnClickListener(new p3(selectContactUI, uVar));
            ArrayList arrayList = selectContactUI.f87444w;
            uVar.setInitialSelection(arrayList);
            arrayList.clear();
            if (uVar.getSelectedList().isEmpty()) {
                LinearLayout linearLayout = selectContactUI.f87435n;
                if (linearLayout == null) {
                    kotlin.jvm.internal.o.o("avatarLl");
                    throw null;
                }
                linearLayout.setVisibility(8);
            }
            selectContactUI.f87443v = uVar;
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
