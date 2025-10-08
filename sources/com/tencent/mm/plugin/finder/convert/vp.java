package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class vp extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f99105d;

    /* renamed from: e */
    public final Object f99106e;

    /* renamed from: f */
    public final String f99107f;

    /* renamed from: g */
    public final com.tencent.mm.protobuf.g f99108g;

    /* renamed from: h */
    public final List f99109h;

    /* renamed from: i */
    public final List f99110i;

    /* renamed from: m */
    public final int f99111m;

    /* renamed from: n */
    public final int f99112n;

    /* renamed from: o */
    public final /* synthetic */ bq f99113o;

    public vp(bq bqVar, Context context, int i16, int i17, Object obj, String wording, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(wording, "wording");
        this.f99113o = bqVar;
        this.f99105d = context;
        this.f99106e = obj;
        this.f99107f = wording;
        this.f99108g = gVar;
        this.f99109h = new ArrayList();
        this.f99110i = new ArrayList();
        int i18 = ((com.tencent.mm.ui.qg.a(context).f196354a - (i17 * 2)) - (i16 * 2)) / 3;
        this.f99111m = i18;
        this.f99112n = (i18 * 4) / 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f99109h).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        LinkedList<FinderMedia> media;
        String string;
        xp holder = (xp) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderObject finderObject = (FinderObject) ((ArrayList) this.f99109h).get(i16);
        int iIntValue = ((Number) ((ArrayList) this.f99110i).get(i16)).intValue();
        int iL = jm2.m1.f281151h.l(finderObject);
        String strG = iL > 0 ? com.tencent.mm.plugin.finder.assist.w2.g(2, iL) : "0";
        TextView textView = holder.f99268e;
        if (textView != null) {
            textView.setText(strG);
        }
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc != null && (media = objectDesc.getMedia()) != null && media.size() > 0) {
            String coverUrl = media.get(0).getCoverUrl();
            if (coverUrl == null || coverUrl.length() == 0) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(media.get(0).getThumbUrl());
                String thumb_url_token = media.get(0).getThumb_url_token();
                sb6.append(thumb_url_token != null ? thumb_url_token : "");
                string = sb6.toString();
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(media.get(0).getCoverUrl());
                String cover_url_token = media.get(0).getCover_url_token();
                sb7.append(cover_url_token != null ? cover_url_token : "");
                string = sb7.toString();
            }
            ImageView imageView = holder.f99267d;
            if (imageView != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.e().b(new oe2.z3(string, f40.f119622f), p1Var.h(oe2.o1.f319043y)).c(imageView);
            }
        }
        holder.itemView.setOnClickListener(new up(iIntValue, this, i16, this.f99113o, finderObject));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.b4n, parent, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        ViewGroup.LayoutParams layoutParams = ((RelativeLayout) viewInflate).getLayoutParams();
        layoutParams.width = this.f99111m;
        int i17 = this.f99112n;
        layoutParams.height = i17;
        xp xpVar = new xp(this.f99113o, viewInflate);
        ImageView imageView = xpVar.f99267d;
        ViewGroup.LayoutParams layoutParams2 = imageView != null ? imageView.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.height = i17;
        }
        return xpVar;
    }
}
