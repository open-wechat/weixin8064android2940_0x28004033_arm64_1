package cz4;

import android.content.Intent;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.m5;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;

/* loaded from: classes7.dex */
public final class s0 extends a2 implements xy4.q, xy4.p {

    /* renamed from: r */
    public xy4.n f207231r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // xy4.p
    public void B2(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemFileUIC", "[onItemClick] position:%s", Integer.valueOf(i16));
        G3();
        bz4.a.d(bz4.a.f18829a, 2, 0, 0, 6, null);
        if (!D3()) {
            u7.k(getActivity(), null);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(getActivity(), "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        intent.putExtra("app_msg_id", item.f440592d);
        intent.putExtra("msg_talker", item.f440597i);
        AppCompatActivity activity = getActivity();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiItemFileUIC", "enterFileProfile", "(Lcom/tencent/mm/ui/chatting/search/multi/bean/FTSMultiNormalResultItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiItemFileUIC", "enterFileProfile", "(Lcom/tencent/mm/ui/chatting/search/multi/bean/FTSMultiNormalResultItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // cz4.a2
    public SpannableString B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((k2) d05.z.f207384a.a(activity).a(k2.class)).f207172f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemFileUIC", "getEmptyResultString >> " + str, null);
        return es2.q.m(getString(R.string.fgw), getString(R.string.fgt), str);
    }

    @Override // cz4.a2
    public xy4.n C3() {
        if (this.f207231r == null) {
            this.f207231r = new xy4.n(getActivity(), this, this);
        }
        xy4.n nVar = this.f207231r;
        kotlin.jvm.internal.o.d(nVar);
        return nVar;
    }

    @Override // xy4.p
    public void K0(View v16, int i16, yy4.f item) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemFileUIC", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        m5 m5Var = new m5(v16.getContext());
        bz4.a.f18829a.b(14);
        m5Var.a(v16, new o0(this, item, v16), new p0(item, this), null);
    }

    @Override // xy4.q
    public h3 c(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bct, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    @Override // xy4.q
    public int getCount() {
        return this.f207064m.size();
    }

    @Override // xy4.q
    public yy4.f getItem(int i16) {
        Object obj = this.f207064m.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (yy4.f) obj;
    }

    @Override // xy4.q
    public void t0(xy4.k holder, int i16, int i17) {
        kotlin.jvm.internal.o.g(holder, "holder");
        yy4.c cVar = (yy4.c) getItem(i16);
        if (x8.K0(cVar.f440583k)) {
            ((b) holder).f207070n.setVisibility(8);
        } else {
            TextView textView = ((b) holder).f207070n;
            textView.setVisibility(0);
            String str = cVar.f440583k;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        ((b) holder).f207069m.setImageResource(cVar.f440582j);
    }
}
