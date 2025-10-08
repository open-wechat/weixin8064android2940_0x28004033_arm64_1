package c04;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import nt0.b2;
import nt0.x1;
import nt0.y7;
import p53.u0;
import r53.i3;
import rg0.j1;
import rt.a0;
import rt.z;
import w90.e;
import x90.x;

/* loaded from: classes.dex */
public final class a implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f18970a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f18971b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f18972c;

    public a(WeakReference weakReference, TextView textView, Context context) {
        this.f18970a = weakReference;
        this.f18971b = textView;
        this.f18972c = context;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper$refreshSrcInfo$1");
        WeakReference weakReference = this.f18970a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper$refreshSrcInfo$1");
            return;
        }
        ImageView imageView = (ImageView) weakReference.get();
        if (imageView == null) {
            SnsMethodCalculate.markEndTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper$refreshSrcInfo$1");
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        Object tag = imageView.getTag();
        o.e(tag, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) tag;
        Context context = this.f18972c;
        TextView textView = this.f18971b;
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && (imageView.getTag() instanceof String) && b2.E(str) && x8.D0(str2, str)) {
            ((w) ((a0) n0.c(a0.class))).getClass();
            q0 q0VarQ0 = b1.ma().q0(str);
            if (q0VarQ0 == null || x8.K0(q0VarQ0.d())) {
                ((w) ((z) n0.c(z.class))).ga(imageView, str);
            } else {
                c.f18975a.a(imageView, d3VarN, q0VarQ0.d(), true);
            }
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            String strC = x1.c(str);
            x xVar = (x) n0.c(x.class);
            float textSize = textView.getTextSize();
            ((e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strC, textSize));
        } else {
            x xVar2 = (x) n0.c(x.class);
            String string = context.getResources().getString(R.string.o8y);
            float textSize2 = textView.getTextSize();
            ((e) xVar2).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize2));
        }
        SnsMethodCalculate.markEndTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper$refreshSrcInfo$1");
    }
}
