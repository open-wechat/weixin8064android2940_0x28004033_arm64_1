package jk4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f280761d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(0);
        this.f280761d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        List list;
        r rVar = this.f280761d;
        ViewGroup viewGroup = (ViewGroup) rVar.findViewById(R.id.rrc);
        if (viewGroup != null) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.cgz);
            TextView textView = (TextView) viewGroup.findViewById(R.id.odf);
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            List list2 = rVar.f280765g;
            ((ArrayList) list2).clear();
            ((LinkedHashMap) rVar.f280766h).clear();
            ViewGroup viewGroup3 = null;
            if (textView != null) {
                d dVar = rVar.f280764f;
                textView.setText(dVar != null ? dVar.f280688b : null);
            }
            d dVar2 = rVar.f280764f;
            int i16 = 8;
            if (((dVar2 == null || (list = dVar2.f280690d) == null) ? 0 : ((ArrayList) list).size()) > 0) {
                d dVar3 = rVar.f280764f;
                kotlin.jvm.internal.o.d(dVar3);
                int size = ((ArrayList) dVar3.f280690d).size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size) {
                        break;
                    }
                    d dVar4 = rVar.f280764f;
                    kotlin.jvm.internal.o.d(dVar4);
                    e eVar = (e) ((ArrayList) dVar4.f280690d).get(i17);
                    View viewInflate = LayoutInflater.from(rVar.getActivity()).inflate(R.layout.dul, viewGroup3);
                    viewGroup2.addView(viewInflate);
                    kotlin.jvm.internal.o.d(viewInflate);
                    ((ArrayList) list2).add(viewInflate);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.ci2);
                    String str = eVar.f280695b;
                    textView2.setText(str);
                    TextView textView3 = (TextView) viewInflate.findViewById(R.id.nxa);
                    String str2 = eVar.f280699f;
                    if (str2.length() > 0) {
                        textView3.setText(str2);
                        textView3.setVisibility(0);
                    } else {
                        textView3.setVisibility(i16);
                    }
                    if (i17 == 0 && (viewFindViewById = viewInflate.findViewById(R.id.d1o)) != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i16));
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHotspotBoxUIC$updateHotspotBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHotspotBoxUIC$updateHotspotBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    viewInflate.setOnClickListener(new p(eVar, rVar, i17, viewGroup, str));
                    i17++;
                    viewGroup3 = null;
                    i16 = 8;
                }
                ImageView imageView = (ImageView) viewGroup.findViewById(R.id.obv);
                d dVar5 = rVar.f280764f;
                kotlin.jvm.internal.o.d(dVar5);
                if ((dVar5.f280692f.length() > 0) && oj.C()) {
                    fj0.a aVar = fj0.e.f229622b;
                    d dVar6 = rVar.f280764f;
                    kotlin.jvm.internal.o.d(dVar6);
                    gj0.c cVarA = aVar.a(dVar6.f280692f);
                    kotlin.jvm.internal.o.d(imageView);
                    ((gj0.b) cVarA).c(imageView);
                    imageView.setVisibility(0);
                } else {
                    d dVar7 = rVar.f280764f;
                    kotlin.jvm.internal.o.d(dVar7);
                    if ((dVar7.f280691e.length() > 0) && !oj.C()) {
                        fj0.a aVar2 = fj0.e.f229622b;
                        d dVar8 = rVar.f280764f;
                        kotlin.jvm.internal.o.d(dVar8);
                        gj0.c cVarA2 = aVar2.a(dVar8.f280691e);
                        kotlin.jvm.internal.o.d(imageView);
                        ((gj0.b) cVarA2).c(imageView);
                        imageView.setVisibility(0);
                    }
                }
                viewGroup.setVisibility(0);
            } else {
                viewGroup.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
