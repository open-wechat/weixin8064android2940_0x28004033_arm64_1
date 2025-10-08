package mf2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.rn0;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberFanListUI f304786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f304787e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderMemberFanListUI finderMemberFanListUI, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f304786d = finderMemberFanListUI;
        this.f304787e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = ((rn0) this.f304787e.f66523d).f409177d;
        int i16 = FinderMemberFanListUI.f114466y;
        FinderMemberFanListUI finderMemberFanListUI = this.f304786d;
        finderMemberFanListUI.getClass();
        StringBuilder sb6 = new StringBuilder("fans contact ");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        m2.j("Finder.FinderMemberFanListUI", sb6.toString(), null);
        ArrayList arrayList = finderMemberFanListUI.f114472v;
        if (linkedList != null) {
            arrayList.addAll(linkedList);
            g gVar = finderMemberFanListUI.f114471u;
            gVar.getClass();
            ArrayList arrayList2 = gVar.f304779e;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            gVar.notifyDataSetChanged();
        }
        int size = arrayList.size();
        m2.j("Finder.FinderMemberFanListUI", "update title %s", Integer.valueOf(size));
        oh5.f0 f0Var = oh5.f0.f319900a;
        m2.j("Finder.FinderMemberFanListUI", "update title %s", f0Var);
        if (size == 0) {
            finderMemberFanListUI.setMMTitle(finderMemberFanListUI.getString(R.string.elg));
        } else {
            finderMemberFanListUI.setMMTitle(finderMemberFanListUI.getString(R.string.em6, Integer.valueOf(size)));
        }
        if (size == 0) {
            TextView textView = finderMemberFanListUI.f114470t;
            if (textView == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            textView.setVisibility(0);
            TextView textView2 = finderMemberFanListUI.f114470t;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            textView2.setText(finderMemberFanListUI.getString(R.string.cug));
        } else {
            TextView textView3 = finderMemberFanListUI.f114470t;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            textView3.setVisibility(8);
        }
        return f0Var;
    }
}
