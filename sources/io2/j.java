package io2;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.c1;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.redpacket.FinderRedPacketScaleLayoutManager;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.n0;
import wj2.b;
import wq4.yt5;
import zl2.b0;
import zl2.c0;
import zl2.d0;
import zl2.e0;
import zl2.f0;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f271723d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar) {
        super(0);
        this.f271723d = pVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        p pVar = this.f271723d;
        MMActivity activity = pVar.f271730d;
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(f0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        f0 f0Var = (f0) c1VarA;
        if (f0Var.f446066d && (f0Var.f446067e.isEmpty() ^ true)) {
            l lVar = new l(pVar);
            m mVar = new m(pVar);
            ArrayList arrayList = f0Var.f446067e;
            if (!arrayList.isEmpty()) {
                v1 v1Var = new v1(f0Var.getActivity());
                View viewInflate = LayoutInflater.from(f0Var.getActivity()).inflate(R.layout.b61, (ViewGroup) null);
                Button button = (Button) viewInflate.findViewById(R.id.lf);
                WxRecyclerView wxRecyclerView = (WxRecyclerView) viewInflate.findViewById(R.id.r2h);
                FinderRedPacketScaleLayoutManager finderRedPacketScaleLayoutManager = new FinderRedPacketScaleLayoutManager(f0Var.getContext(), 0, false);
                wxRecyclerView.setLayoutManager(finderRedPacketScaleLayoutManager);
                wxRecyclerView.N(new zl2.z(f0Var.getActivity()));
                new androidx.recyclerview.widget.v1().b(wxRecyclerView);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new wj2.a((yt5) it.next()));
                }
                wj2.a aVar = (wj2.a) n0.X(arrayList2);
                if (aVar != null) {
                    aVar.f392505e = true;
                }
                WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.uic.FinderPostRedPackCoverUIC$buildItemCoverts$1
                    @Override // c75.s
                    public r getItemConvert(int type) {
                        return new b();
                    }
                }, arrayList2, false);
                f0Var.f446071i = wxRecyclerAdapter;
                wxRecyclerView.setAdapter(wxRecyclerAdapter);
                wxRecyclerView.f(new b0(f0Var, finderRedPacketScaleLayoutManager, button));
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.bzh);
                TextView textView = (TextView) viewInflate.findViewById(R.id.odf);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.ob5);
                if (imageView != null) {
                    imageView.setOnClickListener(new c0(lVar, v1Var));
                }
                oj.p0(textView.getPaint());
                if (button != null) {
                    button.setOnClickListener(new d0(f0Var, finderRedPacketScaleLayoutManager, v1Var));
                }
                button.setEnabled(((yt5) n0.V(arrayList)).getInteger(2) > 0);
                String string = f0Var.getActivity().getResources().getString(R.string.m5s);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                SpannableString spannableString = new SpannableString(string);
                spannableString.setSpan(new rj(string, f0Var.getActivity().getResources().getColor(R.color.a5), f0Var.getActivity().getResources().getColor(R.color.a9e), false, false, new e0(v1Var, mVar)), 0, string.length(), 17);
                if (textView2 != null) {
                    textView2.setOnTouchListener(new w0(f0Var.getActivity()));
                }
                if (textView2 != null) {
                    textView2.setText(spannableString);
                }
                v1Var.k(viewInflate);
                v1Var.q();
            }
        } else {
            pVar.b();
        }
        return oh5.f0.f319900a;
    }
}
