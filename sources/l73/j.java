package l73;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ek;
import com.tencent.mm.ui.lk;
import qa0.v;

/* loaded from: classes7.dex */
public class j implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f296427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f296428b;

    public j(Context context, m mVar) {
        this.f296427a = context;
        this.f296428b = mVar;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        if (bitmap == null || bitmap.isRecycled()) {
            m2.e("MicroMsg.msgquote.MsgQuoteHelp", "dealQuoteTing() bitmap is null", null);
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapA = ek.a(i.p(this.f296427a, bitmap, width, height), true, lk.a(r4, 3), false);
        m mVar = this.f296428b;
        mVar.f296434a.setImageBitmap(bitmapA);
        i.r(mVar.f296434a);
    }
}
