package i22;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import g22.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.jb2;
import wq4.sn2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f266325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f266326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f266327g;

    public l(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, List list, int i16, kotlin.jvm.internal.h0 h0Var) {
        this.f266324d = finderMusicTopicHeaderUIC;
        this.f266325e = list;
        this.f266326f = i16;
        this.f266327g = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jb2 jb2Var;
        LinkedList list;
        Window window;
        View decorView;
        Window window2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initArtist$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266324d;
        if (finderMusicTopicHeaderUIC.f96051g == null) {
            View viewInflate = LayoutInflater.from(finderMusicTopicHeaderUIC.getContext()).inflate(R.layout.adr, (ViewGroup) null, false);
            o9.i iVar = new o9.i(finderMusicTopicHeaderUIC.getContext(), R.style.do_res_0x7f1100fe);
            finderMusicTopicHeaderUIC.f96051g = iVar;
            iVar.setContentView(viewInflate);
            o9.i iVar2 = finderMusicTopicHeaderUIC.f96051g;
            if (iVar2 != null && (window2 = iVar2.getWindow()) != null) {
                window2.setDimAmount(0.4f);
            }
            o9.i iVar3 = finderMusicTopicHeaderUIC.f96051g;
            if (iVar3 != null && (window = iVar3.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.setBackgroundResource(R.drawable.ayr);
            }
            o9.i iVar4 = finderMusicTopicHeaderUIC.f96051g;
            if (iVar4 != null) {
                iVar4.setOnDismissListener(new f0(finderMusicTopicHeaderUIC));
            }
            TextView textView = (TextView) viewInflate.findViewById(R.id.e8x);
            if (textView != null) {
                oj.o0(textView.getPaint(), 0.8f);
                vr2 vr2Var = (vr2) finderMusicTopicHeaderUIC.f11289d;
                textView.setText(textView.getContext().getResources().getString(R.string.eqh, Integer.valueOf((vr2Var == null || (jb2Var = (jb2) vr2Var.getCustom(19)) == null || (list = jb2Var.getList(2)) == null) ? 0 : list.size())));
            }
            View viewFindViewById = viewInflate.findViewById(R.id.e8u);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new g0(finderMusicTopicHeaderUIC));
            }
            WxRecyclerView wxRecyclerView = (WxRecyclerView) viewInflate.findViewById(R.id.e8w);
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(finderMusicTopicHeaderUIC.getActivity(), 1, false));
            ArrayList arrayList2 = new ArrayList();
            Iterator it = this.f266325e.iterator();
            while (it.hasNext()) {
                arrayList2.add(new d22.a((sn2) it.next()));
            }
            wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC$buildItemCoverts$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new c();
                }
            }, arrayList2, false));
        }
        o9.i iVar5 = finderMusicTopicHeaderUIC.f96051g;
        if (iVar5 != null) {
            iVar5.show();
        }
        j22.a aVar = j22.a.f276204a;
        Activity context = finderMusicTopicHeaderUIC.getContext();
        vr2 vr2Var2 = (vr2) finderMusicTopicHeaderUIC.f11289d;
        aVar.b(context, 1, vr2Var2 != null ? (jb2) vr2Var2.getCustom(19) : null, this.f266326f, (String) this.f266327g.f292782d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initArtist$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
