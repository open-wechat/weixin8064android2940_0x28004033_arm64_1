package p93;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import pp2.f5;
import wq4.eg4;
import wq4.f94;

/* loaded from: classes9.dex */
public final class v extends i {

    /* renamed from: i, reason: collision with root package name */
    public final String f325878i;

    public v(n93.a aVar) {
        super(R.layout.bxn, aVar);
        this.f325878i = "MicroMsg.VideoMinusScreenRoundCornerConvert";
    }

    @Override // p93.i, c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        String string2;
        String string3;
        m93.a item = (m93.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.p(holder, item, i16, i17, z16, list);
        MultiTaskInfo multiTaskInfo = item.f303648d;
        eg4 eg4VarE0 = multiTaskInfo.E0();
        TextView textView = (TextView) holder.itemView.findViewById(R.id.jvj);
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.jvb);
        ImageView imageView2 = (ImageView) holder.itemView.findViewById(R.id.jvc);
        boolean zQ = a3.q();
        p1 p1Var = p1.f319052a;
        ij0.i imageLoaderOption = this.f325856g;
        if (zQ) {
            ((f5) n0.c(f5.class)).getClass();
            kotlin.jvm.internal.o.d(imageView);
            if (eg4VarE0 == null || (string3 = eg4VarE0.getString(5)) == null) {
                string3 = "";
            }
            p1Var.a().c(new oe2.w(string3, f40.W), imageView, p1Var.h(o1.f319029h));
        } else {
            fj0.a aVar = fj0.e.f229622b;
            if (eg4VarE0 == null || (string = eg4VarE0.getString(5)) == null) {
                string = "";
            }
            kotlin.jvm.internal.o.d(imageView);
            aVar.c(string, imageView, imageLoaderOption);
        }
        o93.a aVar2 = o93.a.f317424a;
        kotlin.jvm.internal.o.d(textView);
        if (eg4VarE0 == null || (string2 = eg4VarE0.getString(0)) == null) {
            string2 = "";
        }
        textView.setText(aVar2.c(textView, string2, this.f325857h));
        boolean z17 = true;
        if (eg4VarE0 != null) {
            kotlin.jvm.internal.o.d(imageView2);
            int integer = eg4VarE0.getInteger(6);
            String string4 = eg4VarE0.getString(2);
            kotlin.jvm.internal.o.g(imageLoaderOption, "imageLoaderOption");
            imageView2.setVisibility(8);
            Drawable drawable = imageView2.getDrawable();
            if (drawable != null) {
                drawable.setColorFilter(null);
            }
            m2.j("MicroMsg.MinusScreen.ViewUtils", "authType = " + integer + ", authIconUrl = " + string4, null);
            imageView2.setVisibility(0);
            if (integer <= 0) {
                imageView2.setVisibility(8);
            } else if (integer == 1) {
                if (string4 == null || string4.length() == 0) {
                    imageView2.setImageDrawable(gk.e(imageView2.getContext(), R.raw.icons_filled_star_identify, is4.a.d(imageView2.getContext(), R.color.Orange_100)));
                } else if (a3.q()) {
                    fj0.d dVarE = p1Var.e();
                    ((f5) n0.c(f5.class)).getClass();
                    dVarE.c(new z3(string4, f40.f119621e), imageView2, p1Var.h(o1.f319025d));
                } else {
                    fj0.e.f229622b.c(string4, imageView2, imageLoaderOption);
                }
            } else if (integer == 2) {
                imageView2.setImageResource(R.raw.icons_filled_star_identify_enterprise);
            } else if (integer != 100) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(8);
            }
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.jve);
        weImageView.setImageResource(R.raw.icons_outlined_playbtn);
        weImageView.setIconColor(holder.f20431e.getResources().getColor(R.color.f35393an));
        if (eg4VarE0.getBoolean(7)) {
            weImageView.setVisibility(8);
        } else {
            weImageView.setVisibility(0);
        }
        TextView textView2 = (TextView) holder.n(R.id.jvi);
        int integer2 = multiTaskInfo.E0().getInteger(3);
        textView2.setText(o(integer2 / 60) + ':' + o(integer2 % 60));
        textView2.setVisibility(8);
        MMImageView mMImageView = (MMImageView) holder.itemView.findViewById(R.id.jvo);
        WeImageView weImageView2 = (WeImageView) holder.itemView.findViewById(R.id.jvg);
        if (multiTaskInfo.field_type == 25) {
            mMImageView.setBackground(new ColorDrawable(-16777216));
            mMImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            return;
        }
        if (mMImageView.getVisibility() == 8) {
            f94 f94Var = new f94();
            try {
                f94Var.parseFrom(multiTaskInfo.field_data);
            } catch (Throwable th6) {
                m2.e(this.f325878i, "MegaVideoFloatBallInfo parse fail", th6);
            }
            String string5 = f94Var.getString(10);
            String str = string5 != null ? string5 : "";
            if (x8.K0(str)) {
                z17 = false;
            } else {
                mMImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                mMImageView.setBackgroundColor(-16777216);
                if (a3.q()) {
                    fj0.d dVarE2 = p1Var.e();
                    ((f5) n0.c(f5.class)).getClass();
                    gj0.c cVarB = dVarE2.b(new z3(str, f40.f119622f), p1Var.h(o1.f319025d));
                    s sVar = new s(mMImageView);
                    cVarB.getClass();
                    cVarB.f247285d = sVar;
                    cVarB.c(mMImageView);
                } else {
                    fj0.e.f229622b.g(str, mMImageView, imageLoaderOption, new u(mMImageView));
                }
            }
            if (z17) {
                mMImageView.setVisibility(0);
                weImageView2.setVisibility(8);
                weImageView.setVisibility(0);
                return;
            }
        }
        mMImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        mMImageView.setBackground(null);
    }

    @Override // p93.i, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }

    @Override // p93.i
    public String n(Context context, m93.a item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        MultiTaskInfo multiTaskInfo = item.f303648d;
        return x8.K0(multiTaskInfo.E0().getString(0)) ? context.getResources().getString(R.string.gvh) : multiTaskInfo.E0().getString(0);
    }

    @Override // p93.i
    public void q(Bitmap bitmap, ImageView imgView) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        kotlin.jvm.internal.o.g(imgView, "imgView");
        super.q(bitmap, imgView);
        ah0.v.V(new q(bitmap, imgView));
    }
}
