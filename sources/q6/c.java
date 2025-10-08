package q6;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import bm5.v;
import coil.size.Size;
import java.io.FileNotFoundException;
import java.io.InputStream;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f333437a;

    public c(Context context) {
        o.g(context, "context");
        this.f333437a = context;
    }

    @Override // q6.g
    public boolean a(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        return o.b(data.getScheme(), "content");
    }

    @Override // q6.g
    public Object b(l6.a aVar, Object obj, Size size, o6.k kVar, Continuation continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        Uri data = (Uri) obj;
        o.g(data, "data");
        boolean z16 = o.b(data.getAuthority(), "com.android.contacts") && o.b(data.getLastPathSegment(), "display_photo");
        Context context = this.f333437a;
        if (z16) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(data, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor == null ? null : assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + data + "'.").toString());
            }
        } else {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(data);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to open '" + data + "'.").toString());
            }
        }
        return new n(v.b(v.f(inputStreamOpenInputStream)), context.getContentResolver().getType(data), o6.d.DISK);
    }

    @Override // q6.g
    public String c(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        String string = data.toString();
        o.f(string, "data.toString()");
        return string;
    }
}
