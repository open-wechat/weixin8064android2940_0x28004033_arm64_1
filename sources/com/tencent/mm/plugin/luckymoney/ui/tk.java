package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Xml;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import org.xmlpull.v1.XmlPullParserException;
import wq4.em3;
import wq4.rw;

/* loaded from: classes10.dex */
public class tk implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f138849a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f138850b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138851c;

    public tk(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, String str, int i16) {
        this.f138851c = luckyMoneyPickEnvelopeUI;
        this.f138849a = str;
        this.f138850b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do doCheckAndUseTimeLimitPromo errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138851c;
        Dialog dialog = luckyMoneyPickEnvelopeUI.C;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "retcode: %s", Integer.valueOf(((rw) fVar.f66523d).f409359d));
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (fVar2 != null && ((rw) fVar2).f409359d == 0) {
                Intent intent = new Intent();
                em3 em3VarL6 = LuckyMoneyPickEnvelopeUI.L6(luckyMoneyPickEnvelopeUI, this.f138849a);
                if (em3VarL6 != null) {
                    try {
                        intent.putExtra("key_envelope_source", em3VarL6.toByteArray());
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyPickEnvelopeUI", e16, "", new Object[0]);
                    }
                    luckyMoneyPickEnvelopeUI.setResult(-1, intent);
                    if (em3VarL6.f398304o == 3) {
                        LuckyMoneyEnvelopeTouchRecyclerView luckyMoneyEnvelopeTouchRecyclerView = luckyMoneyPickEnvelopeUI.f137863m;
                        int i16 = this.f138850b;
                        am amVar = (am) luckyMoneyEnvelopeTouchRecyclerView.o0(i16);
                        ViewGroup viewGroup = (ViewGroup) luckyMoneyPickEnvelopeUI.f137863m.o0(i16).itemView;
                        int width = amVar.f138076v.getWidth();
                        int height = amVar.f138076v.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(config);
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(height));
                        arrayList.add(Integer.valueOf(width));
                        Object obj2 = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "doReceiveAnimation", "(I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "doReceiveAnimation", "(I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                        amVar.f138077w.draw(new Canvas(bitmapCreateBitmap));
                        amVar.f138076v.setImageBitmap(bitmapCreateBitmap);
                        amVar.f138076v.setVisibility(0);
                        amVar.f138077w.setVisibility(4);
                        AppCompatActivity context = luckyMoneyPickEnvelopeUI.getContext();
                        n5.c1 c1Var = new n5.c1(context);
                        XmlResourceParser xml = context.getResources().getXml(R.transition.f50349a);
                        try {
                            try {
                                Transition transitionB = c1Var.b(xml, Xml.asAttributeSet(xml), null);
                                xml.close();
                                TransitionSet transitionSet = (TransitionSet) transitionB;
                                transitionSet.U(new wk(luckyMoneyPickEnvelopeUI, amVar));
                                n5.g1.a(viewGroup, transitionSet);
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) amVar.f138076v.getLayoutParams();
                                marginLayoutParams.width = is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), 256);
                                marginLayoutParams.height = is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), v2helper.EMethodSetSpkEnhance);
                                marginLayoutParams.topMargin = is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), 12);
                                amVar.f138076v.setLayoutParams(marginLayoutParams);
                                View viewFindViewById = amVar.itemView.findViewById(R.id.f42076ik4);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(4);
                                Collections.reverse(arrayList2);
                                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "doReceiveAnimation", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "doReceiveAnimation", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                amVar.f138078x.setVisibility(8);
                                amVar.f138079y.setVisibility(8);
                                View viewFindViewById2 = amVar.itemView.findViewById(R.id.ikc);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(0);
                                Collections.reverse(arrayList3);
                                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "doReceiveAnimation", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "doReceiveAnimation", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            } catch (IOException e17) {
                                throw new InflateException(xml.getPositionDescription() + ": " + e17.getMessage(), e17);
                            } catch (XmlPullParserException e18) {
                                throw new InflateException(e18.getMessage(), e18);
                            }
                        } catch (Throwable th6) {
                            xml.close();
                            throw th6;
                        }
                    }
                }
            } else if (fVar2 != null && !com.tencent.mm.sdk.platformtools.x8.K0(((rw) fVar2).f409360e)) {
                com.tencent.mm.wallet_core.ui.r1.O(luckyMoneyPickEnvelopeUI.getContext(), ((rw) fVar.f66523d).f409360e);
            }
        } else {
            com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyPickEnvelopeUI.getContext(), fVar.f66522c);
        }
        return null;
    }
}
