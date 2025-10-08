package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class n extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f127137d;

    /* renamed from: e */
    public final List f127138e;

    /* renamed from: f */
    public final int f127139f;

    /* renamed from: g */
    public final int f127140g;

    /* renamed from: h */
    public int f127141h;

    /* renamed from: i */
    public final /* synthetic */ w f127142i;

    public n(w wVar, Context context, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f127142i = wVar;
        this.f127137d = context;
        this.f127138e = new ArrayList();
        int i19 = (((com.tencent.mm.ui.qg.a(context).f196354a - (i17 * 2)) - (i16 * 2)) - (i18 * 2)) / 3;
        this.f127139f = i19;
        this.f127140g = (i19 * 4) / 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f127138e).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        LinkedList<FinderMedia> media;
        String string;
        p holder = (p) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderObject finderObject = (FinderObject) ((ArrayList) this.f127138e).get(i16);
        TextView textView = holder.f127332e;
        if (textView != null) {
            textView.setText(com.tencent.mm.plugin.finder.assist.w2.g(2, finderObject.getLikeCount()));
        }
        WeImageView weImageView = holder.f127333f;
        if (weImageView != null) {
            Context context = this.f127137d;
            weImageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_little_like, context.getResources().getColor(R.color.an)));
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
            ImageView imageView = holder.f127331d;
            if (imageView != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                gj0.c cVarB = p1Var.e().b(new oe2.z3(string, com.tencent.mm.plugin.finder.storage.f40.f119622f), p1Var.h(oe2.o1.f319039u));
                cVarB.f247286e = null;
                cVarB.c(imageView);
            }
        }
        holder.itemView.setOnClickListener(new m(finderObject, this, holder, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ade, parent, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        ViewGroup.LayoutParams layoutParams = ((RelativeLayout) viewInflate).getLayoutParams();
        layoutParams.width = this.f127139f;
        int i17 = this.f127140g;
        layoutParams.height = i17;
        p pVar = new p(this.f127142i, viewInflate);
        ImageView imageView = pVar.f127331d;
        ViewGroup.LayoutParams layoutParams2 = imageView != null ? imageView.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.height = i17;
        }
        return pVar;
    }
}
