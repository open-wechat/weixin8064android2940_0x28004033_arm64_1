package hg1;

import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import java.util.HashSet;

/* loaded from: classes14.dex */
public class d0 {

    /* renamed from: b, reason: collision with root package name */
    public final String f261342b;

    /* renamed from: c, reason: collision with root package name */
    public final int f261343c;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f261341a = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public int f261344d = 0;

    /* renamed from: e, reason: collision with root package name */
    public InputStream f261345e = null;

    public d0(String str) {
        this.f261342b = null;
        this.f261343c = 0;
        this.f261342b = str;
        int iL = (int) w6.l(str);
        this.f261343c = iL;
        if (iL < 0) {
            this.f261343c = 0;
        }
    }
}
