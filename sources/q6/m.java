package q6;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import bm5.v;
import coil.size.Size;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import org.xmlpull.v1.XmlPullParserException;
import pl5.i0;
import w3.q;
import wk5.h0;
import wk5.n0;

/* loaded from: classes12.dex */
public final class m implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f333452a;

    /* renamed from: b, reason: collision with root package name */
    public final o6.h f333453b;

    public m(Context context, o6.h drawableDecoder) {
        o.g(context, "context");
        o.g(drawableDecoder, "drawableDecoder");
        this.f333452a = context;
        this.f333453b = drawableDecoder;
    }

    @Override // q6.g
    public boolean a(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        return o.b(data.getScheme(), "android.resource");
    }

    @Override // q6.g
    public Object b(l6.a aVar, Object obj, Size size, o6.k kVar, Continuation continuation) throws XmlPullParserException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        Drawable bitmapDrawable;
        Uri uri = (Uri) obj;
        String authority = uri.getAuthority();
        boolean z16 = true;
        if (authority == null || !(!n0.K(authority))) {
            authority = null;
        }
        if (authority == null) {
            throw new IllegalStateException(o.m("Invalid android.resource URI: ", uri));
        }
        List<String> pathSegments = uri.getPathSegments();
        o.f(pathSegments, "data.pathSegments");
        String str = (String) ph5.n0.i0(pathSegments);
        Integer numG = str != null ? h0.g(str) : null;
        if (numG == null) {
            throw new IllegalStateException(o.m("Invalid android.resource URI: ", uri));
        }
        int iIntValue = numG.intValue();
        Context context = kVar.f316774a;
        Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(authority);
        o.f(resourcesForApplication, "context.packageManager.g\u2026rApplication(packageName)");
        TypedValue typedValue = new TypedValue();
        resourcesForApplication.getValue(iIntValue, typedValue, true);
        CharSequence path = typedValue.string;
        o.f(path, "path");
        String string = path.subSequence(n0.L(path, '/', 0, false, 6, null), path.length()).toString();
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        o.f(singleton, "getSingleton()");
        String strA = z6.d.a(singleton, string);
        boolean zB = o.b(strA, "text/xml");
        o6.d dVar = o6.d.DISK;
        if (!zB) {
            InputStream inputStreamOpenRawResource = resourcesForApplication.openRawResource(iIntValue);
            o.f(inputStreamOpenRawResource, "resources.openRawResource(resId)");
            return new n(v.b(v.f(inputStreamOpenRawResource)), strA, dVar);
        }
        if (o.b(authority, context.getPackageName())) {
            bitmapDrawable = z6.c.a(context, iIntValue);
        } else {
            XmlResourceParser xml = resourcesForApplication.getXml(iIntValue);
            o.f(xml, "resources.getXml(resId)");
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found.");
            }
            Resources.Theme theme = context.getTheme();
            ThreadLocal threadLocal = q.f388726a;
            Drawable drawableA = w3.l.a(resourcesForApplication, iIntValue, theme);
            if (drawableA == null) {
                throw new IllegalStateException(o.m("Invalid resource ID: ", Integer.valueOf(iIntValue)).toString());
            }
            bitmapDrawable = drawableA;
        }
        if (!(bitmapDrawable instanceof o5.d) && !(bitmapDrawable instanceof VectorDrawable)) {
            z16 = false;
        }
        if (z16) {
            Bitmap bitmapA = this.f333453b.a(bitmapDrawable, kVar.f316775b, size, kVar.f316777d, kVar.f316778e);
            Resources resources = context.getResources();
            o.f(resources, "context.resources");
            bitmapDrawable = new BitmapDrawable(resources, bitmapA);
        }
        return new e(bitmapDrawable, z16, dVar);
    }

    @Override // q6.g
    public String c(Object obj) {
        Uri data = (Uri) obj;
        o.g(data, "data");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(data);
        sb6.append('-');
        Configuration configuration = this.f333452a.getResources().getConfiguration();
        o.f(configuration, "context.resources.configuration");
        i0 i0Var = z6.d.f442014a;
        sb6.append(configuration.uiMode & 48);
        return sb6.toString();
    }
}
