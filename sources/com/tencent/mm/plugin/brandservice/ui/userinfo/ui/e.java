package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.x1;
import p53.u0;
import ph5.d0;
import rt.c0;
import wq4.jl;
import wq4.rj;

/* loaded from: classes4.dex */
public final class e extends r {
    @Override // c75.r
    public int e() {
        return R.layout.f44353o6;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Exception {
        String string;
        String str;
        a item = (a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.jbb);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.jbe);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) holder.itemView.findViewById(R.id.jbc);
        jl jlVar = item.f89189d;
        String str2 = jlVar.f402500g;
        if (x8.K0(jlVar.f402501h)) {
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            textView.setText(x1.c(str2));
        } else {
            textView.setText(jlVar.f402501h);
        }
        ((w) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str2);
        if (bitmapA != null) {
            imageView.setImageBitmap(x.o0(bitmapA, false, bitmapA.getWidth() / 2));
        } else {
            wu0.f fVar = new wu0.f();
            fVar.f417296q = R.drawable.bgo;
            fVar.f417282c = true;
            fVar.f417299t = true;
            vu0.a.b().h(jlVar.f402502i, imageView, fVar.a());
        }
        LinkedList linkedList = jlVar.f402498e;
        kotlin.jvm.internal.o.e(linkedList, "null cannot be cast to non-null type java.util.LinkedList<com.tencent.mm.protocal.protobuf.BizManageScopeItem>");
        ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((rj) it.next()).f409093e);
        }
        String[] wordings = (String[]) arrayList.toArray(new String[0]);
        f fVar2 = f.f89200a;
        kotlin.jvm.internal.o.d(mMNeat7extView);
        kotlin.jvm.internal.o.g(wordings, "wordings");
        if (wordings.length == 0) {
            string = mMNeat7extView.getContext().getString(R.string.ana);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else if (wordings.length == 1) {
            string = wordings[0];
        } else {
            int length = wordings.length;
            int i18 = 0;
            String strB = "";
            for (int i19 = 0; i19 < length; i19++) {
                strB = fVar2.b(wordings, i19);
                if (fVar2.a(mMNeat7extView, strB)) {
                    break;
                }
                i18 = i19;
            }
            if (i18 < 1) {
                string = strB;
            } else {
                String string2 = "";
                while (-1 < i18) {
                    String strB2 = fVar2.b(wordings, i18);
                    int length2 = (wordings.length - 1) - i18;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(strB2);
                    if (length2 > 0) {
                        String string3 = mMNeat7extView.getContext().getString(R.string.and);
                        kotlin.jvm.internal.o.f(string3, "getString(...)");
                        str = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(length2)}, 1));
                        kotlin.jvm.internal.o.f(str, "format(...)");
                    } else {
                        str = "";
                    }
                    sb6.append(str);
                    string2 = sb6.toString();
                    if (!fVar2.a(mMNeat7extView, string2)) {
                        break;
                    } else {
                        i18--;
                    }
                }
                string = string2;
            }
        }
        mMNeat7extView.b(string);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
