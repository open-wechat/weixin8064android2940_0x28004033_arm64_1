package mh1;

import android.content.ContentResolver;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f304960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f304961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String[] strArr, Uri uri) {
        super(0);
        this.f304960d = strArr;
        this.f304961e = uri;
    }

    @Override // di5.a
    public Object invoke() {
        Uri uri = this.f304961e;
        if (this.f304960d.length == 0) {
            return null;
        }
        ContentResolver contentResolver = a3.f181960a.getContentResolver();
        try {
            Objects.toString(uri);
            return contentResolver.query(this.f304961e, this.f304960d, null, null, null);
        } catch (Exception e16) {
            m2.e("WxDocumentFile", "Fail to query. uri=" + uri + ", exception=" + e16, null);
            return null;
        }
    }
}
