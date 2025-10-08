package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.cb;
import java.util.ArrayList;
import java.util.List;
import p64.z1;

/* loaded from: classes7.dex */
public final class c extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f163354e;

    public c(di5.a aVar) {
        this.f163354e = aVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.czx;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String str;
        c64.b item = (c64.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.h5z);
        imageView.setImageResource(R.raw.default_avatar);
        w54.b bVarK = r44.f0.f341985a.k();
        TextView textView = (TextView) holder.n(R.id.om8);
        int iA = bVarK.a();
        String str2 = "";
        Context context = holder.f20431e;
        textView.setText(iA != 1 ? iA != 2 ? "" : context.getString(R.string.jw_) : context.getString(R.string.jwa, Integer.valueOf(bVarK.f389063b)));
        if (bVarK.f389063b > 0) {
            str2 = bVarK.f389064c;
        } else {
            w54.a aVar = bVarK.f389062a;
            if (aVar != null && (str = aVar.f389061a) != null) {
                str2 = str;
            }
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(imageView, str2, 0.1f);
        View view = holder.itemView;
        FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
        if (frameLayout != null) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ArrayList arrayList = ((cb) zVar.a((AppCompatActivity) context).a(cb.class)).f163852e;
            if (arrayList.size() > 1) {
                arrayList.get(0);
            }
            frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), is4.a.h(context, R.dimen.f36506cn));
        }
        holder.n(R.id.f41913hv2).setOnClickListener(new b(holder, this));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.f41913hv2);
        float fB = is4.a.b(recyclerView.getContext(), 4);
        boolean z16 = (4 & 12) != 0;
        boolean z17 = (12 & 8) != 0;
        if (viewN != null) {
            viewN.setOutlineProvider(new z1(z16, z17, fB));
        }
        if (viewN == null) {
            return;
        }
        viewN.setClipToOutline(true);
    }
}
