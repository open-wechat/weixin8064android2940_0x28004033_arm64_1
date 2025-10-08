package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.n62;
import wq4.o00;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveVoteHistoryItemUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveVoteHistoryItemUI extends MMLiveFinderUI {

    /* renamed from: s, reason: collision with root package name */
    public ap2.c0 f103652s;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.anj;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String string;
        LinkedList list;
        LinkedList<o00> list2;
        super.onCreate(bundle);
        int color = getResources().getColor(R.color.f35332c);
        setNavigationbarColor(color);
        setActionbarColor(color);
        getWindow().setStatusBarColor(color);
        hideActionbarLine();
        setMMTitle("");
        setBackBtn(new gd(this));
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.p9e);
        this.f103652s = new ap2.c0();
        n62 n62Var = new n62();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("finderlivedetailparamvotinginfo");
        if (byteArrayExtra == null) {
            n62Var = null;
        } else {
            try {
                n62Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (n62Var != null && (list2 = n62Var.getList(2)) != null) {
            for (o00 o00Var : list2) {
                String string2 = o00Var.getString(1);
                if (string2 == null) {
                    string2 = "";
                }
                arrayList.add(new ap2.b0(string2, o00Var.getInteger(3)));
            }
        }
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        wxRecyclerView.setAdapter(this.f103652s);
        ap2.c0 c0Var = this.f103652s;
        if (c0Var != null) {
            ArrayList arrayList2 = c0Var.f8499d;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            c0Var.notifyDataSetChanged();
        }
        TextView textView = (TextView) findViewById(R.id.p9k);
        String string3 = n62Var != null ? n62Var.getString(12) : null;
        int size = 0;
        if (string3 == null || string3.length() == 0) {
            string = getContext().getResources().getString(R.string.ejj);
        } else {
            Resources resources = getContext().getResources();
            Object[] objArr = new Object[1];
            objArr[0] = n62Var != null ? n62Var.getString(12) : null;
            string = resources.getString(R.string.eji, objArr);
        }
        textView.setText(string);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.p9g);
        if ((n62Var != null ? n62Var.getInteger(6) : 0) > 0) {
            ((TextView) findViewById(R.id.p9f)).setText(qp4.m1.g(getContext().getString(R.string.ejq), (n62Var != null ? n62Var.getInteger(6) : 0) * 1000));
        } else {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.p9p);
        if ((n62Var != null ? n62Var.getInteger(7) : 0) > 0) {
            TextView textView2 = (TextView) findViewById(R.id.p9o);
            Integer numValueOf = n62Var != null ? Integer.valueOf(n62Var.getInteger(4)) : null;
            if (numValueOf != null && numValueOf.intValue() == 4) {
                textView2.setText(getContext().getResources().getString(R.string.ejn));
            } else {
                Resources resources2 = getContext().getResources();
                Object[] objArr2 = new Object[1];
                objArr2[0] = String.valueOf((n62Var != null ? n62Var.getInteger(7) : 0) / 60);
                textView2.setText(resources2.getString(R.string.eju, objArr2));
            }
        } else {
            linearLayout2.setVisibility(8);
        }
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.p9i);
        String string4 = n62Var != null ? n62Var.getString(1) : null;
        if (string4 == null || string4.length() == 0) {
            linearLayout3.setVisibility(8);
        } else {
            ((TextView) findViewById(R.id.p9m)).setText(String.valueOf(n62Var != null ? n62Var.getString(1) : null));
        }
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.p9d);
        if (n62Var != null && (list = n62Var.getList(2)) != null) {
            size = list.size();
        }
        if (size <= 0) {
            linearLayout4.setVisibility(8);
        }
    }
}
