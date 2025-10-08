package com.tencent.mm.plugin.base.stub;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class h0 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Uri f88333h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f88334i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String[] f88335j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ MatrixCursor f88336k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WXCommProvider f88337l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(WXCommProvider wXCommProvider, long j16, Cursor cursor, Uri uri, int i16, String[] strArr, MatrixCursor matrixCursor) {
        super(j16, cursor);
        this.f88337l = wXCommProvider;
        this.f88333h = uri;
        this.f88334i = i16;
        this.f88335j = strArr;
        this.f88336k = matrixCursor;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        this.f88333h.toString();
        int i16 = this.f88334i;
        if (i16 != 1) {
            m2.e("MicroMsg.WXCommProvider", "query fail, invalid code = %d", Integer.valueOf(i16));
            return null;
        }
        String[] strArr = this.f88335j;
        int length = strArr.length;
        int i17 = 0;
        while (true) {
            MatrixCursor matrixCursor = this.f88336k;
            if (i17 >= length) {
                matrixCursor.getCount();
                return matrixCursor;
            }
            String str = strArr[i17];
            matrixCursor.addRow(new String[]{str, this.f88337l.f88254e.getString(str, "")});
            i17++;
        }
    }
}
