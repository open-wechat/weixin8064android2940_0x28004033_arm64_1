package f42;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.edit.FinderLiveFixRatioPhoneEditPluginLayout;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.sj;
import gk.u;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import qb2.nc;
import qq4.q;
import s00.x0;
import vj.p9;
import zd2.v0;
import zd2.z0;

/* loaded from: classes13.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFixRatioPhoneEditPluginLayout f225863d;

    public i(FinderLiveFixRatioPhoneEditPluginLayout finderLiveFixRatioPhoneEditPluginLayout) {
        this.f225863d = finderLiveFixRatioPhoneEditPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        String str;
        String description;
        int i16;
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout$setLiveEditLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i17 = FinderLiveFixRatioPhoneEditPluginLayout.f99536x;
        FinderLiveFixRatioPhoneEditPluginLayout finderLiveFixRatioPhoneEditPluginLayout = this.f225863d;
        q qVar = finderLiveFixRatioPhoneEditPluginLayout.getEditPhotoWrapper().f290184o;
        o.e(qVar, "null cannot be cast to non-null type com.tencent.mm.presenter.DrawingPresenter");
        qq4.n nVar = (qq4.n) qVar;
        Rect rect = new Rect(nVar.f339129a.getBaseBoardView().getAliveRect());
        if (nVar.f() instanceof u) {
            u uVar = (u) nVar.f();
            uVar.getClass();
            RectF rectF = new RectF(uVar.f247814v);
            Matrix matrix = new Matrix();
            uVar.h().invert(matrix);
            matrix.mapRect(rectF);
            rect = new Rect();
            rectF.round(rect);
        }
        Bitmap bitmap = nVar.f339134f;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        x.F(nVar.f339130b.f383235d, options);
        float height = (options.outHeight * 1.0f) / bitmap.getHeight();
        float width = (options.outWidth * 1.0f) / bitmap.getWidth();
        if (height <= width) {
            height = width;
        }
        if (height == 0.0f) {
            height = 1.0f;
        }
        int i18 = nVar.f339140l;
        if (i18 > 0 && nVar.f339139k > 0) {
            height = (i18 * 1.0f) / bitmap.getHeight();
            float width2 = (nVar.f339139k * 1.0f) / bitmap.getWidth();
            if (height > width2) {
                height = width2;
            }
        }
        float fC = nVar.f339129a.getBaseBoardView().c(nVar.f339129a.getBaseBoardView().getMainMatrix());
        Matrix matrix2 = new Matrix();
        matrix2.postScale(height, height, 0.0f, 0.0f);
        matrix2.postRotate(-fC);
        if (nVar.f339129a.getConfig().f383232a == p9.VIDEO_COVER) {
            rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        } else if (nVar.f339137i > 0.0f) {
            nVar.h(bitmap, rect);
            float fWidth = (float) ((rect.width() * 1.0d) / rect.height());
            m2.j("MicroMsg.DrawingPresenter", "[saveEditPhoto] clipRectF:%s w:%s h:%s ratio:%f", rect, Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Float.valueOf(fWidth));
            double d16 = fWidth;
            float f16 = nVar.f339137i;
            double d17 = f16;
            if (d16 >= d17 - 0.06d && d16 <= d17 + 0.06d) {
                str = "MicroMsg.DrawingPresenter";
            } else if (f16 > fWidth) {
                int iCenterY = rect.centerY();
                int iWidth = (int) ((rect.width() * 1.0f) / nVar.f339137i);
                str = "MicroMsg.DrawingPresenter";
                m2.j(str, "clipRect.width() : " + rect.width() + " new height:" + iWidth, null);
                int i19 = iWidth / 2;
                rect.top = iCenterY - i19;
                rect.bottom = iCenterY + i19;
                m2.j(str, "top :" + rect.top + " bottom:" + rect.bottom, null);
            } else {
                str = "MicroMsg.DrawingPresenter";
                int iCenterX = rect.centerX();
                int iHeight = (int) (rect.height() * 1.0f * nVar.f339137i);
                m2.j(str, "clipRect.height() : " + rect.height() + " new width:" + iHeight, null);
                int i26 = iHeight / 2;
                rect.left = iCenterX - i26;
                rect.right = iCenterX + i26;
                m2.j(str, "left :" + rect.left + " right:" + rect.right + " cropRectRatio:" + nVar.f339137i, null);
            }
            m2.j(str, "ratio clipRect :" + ((rect.width() * 1.0f) / rect.height()), null);
        } else {
            nVar.h(bitmap, rect);
        }
        Bitmap bitmapK = nVar.k(bitmap, rect, fC, options, matrix2);
        Context context = finderLiveFixRatioPhoneEditPluginLayout.getContext();
        o.d(context);
        o9.i iVar = new o9.i(context, R.style.do_res_0x7f1100fe);
        View viewInflate = View.inflate(finderLiveFixRatioPhoneEditPluginLayout.getContext(), R.layout.bqs, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.hrq);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = is4.a.b(finderLiveFixRatioPhoneEditPluginLayout.getContext(), 64) + nk.c(finderLiveFixRatioPhoneEditPluginLayout.getContext());
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.nby);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.nfs);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.nc9);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.nft);
        o.d(textView2);
        sj.a(textView2);
        o.d(textView3);
        sj.a(textView3);
        sj.a(textView);
        imageView.setImageBitmap(bitmapK);
        imageView2.setImageBitmap(bitmapK);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(R.id.s6s);
        if (imageView3 != null) {
            imageView3.setImageDrawable(gk.e(imageView3.getContext(), R.raw.icons_filled_channel, is4.a.d(imageView3.getContext(), R.color.a7)));
        }
        ((v4) ((x0) n0.c(x0.class))).getClass();
        tb2.e eVar = nc.E;
        if (eVar == null) {
            description = null;
        } else if (!((v0) eVar.a(v0.class)).W4() ? (description = (String) ((g3) ((z0) eVar.a(z0.class)).f444370q).getValue()) == null : !((finderObject = ((v0) eVar.a(v0.class)).f444180m) != null && (objectDesc = finderObject.getObjectDesc()) != null && (description = objectDesc.getDescription()) != null)) {
            description = "";
        }
        String str2 = description != null ? description : "";
        boolean zFa = ((r00.i) ((ac.e) n0.c(ac.e.class))).fa();
        boolean z16 = ((r00.i) ((ac.e) n0.c(ac.e.class))).aa() || ((r00.i) ((ac.e) n0.c(ac.e.class))).da();
        m2.j("MicroMsg.EditPhotoPluginLayout", "previewBtnOnClick: desc=" + str2 + ", enableShowDescInSquare=" + zFa + ", enableShowDescInForward=" + z16, null);
        if (str2.length() > 0) {
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            Context context2 = a3.f181960a;
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = a0.i(context2, str2);
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.n8d);
            if (textView4 == null) {
                i16 = 0;
            } else if (z16) {
                i16 = 0;
                textView4.setVisibility(0);
                textView4.setText(spannableStringI);
            } else {
                i16 = 0;
                textView4.setVisibility(8);
            }
            TextView textView5 = (TextView) viewInflate.findViewById(R.id.ebv);
            if (textView5 != null) {
                if (zFa) {
                    textView5.setVisibility(i16);
                    textView5.setText(spannableStringI);
                } else {
                    textView5.setVisibility(8);
                }
            }
        } else {
            TextView textView6 = (TextView) viewInflate.findViewById(R.id.n8d);
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = (TextView) viewInflate.findViewById(R.id.ebv);
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
        }
        TextView textView8 = (TextView) viewInflate.findViewById(R.id.s6t);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.s6r);
        x0 x0Var = (x0) n0.c(x0.class);
        o.d(textView8);
        o.d(imageView4);
        ((v4) x0Var).Rd(null, textView8, imageView4);
        ImageView imageView5 = (ImageView) viewInflate.findViewById(R.id.e_e);
        TextView textView9 = (TextView) viewInflate.findViewById(R.id.fuv);
        ImageView imageView6 = (ImageView) viewInflate.findViewById(R.id.a85);
        x0 x0Var2 = (x0) n0.c(x0.class);
        o.d(textView9);
        o.d(imageView6);
        ((v4) x0Var2).Rd(imageView5, textView9, imageView6);
        textView.setOnClickListener(new h(iVar));
        iVar.setContentView(viewInflate);
        iVar.show();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout$setLiveEditLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
