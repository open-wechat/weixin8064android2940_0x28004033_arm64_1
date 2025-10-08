package tn0;

import com.tencent.mm.sdk.platformtools.x8;
import dm.g;
import java.util.Map;
import kotlin.jvm.internal.o;
import rn0.h;
import rn0.q;

/* loaded from: classes7.dex */
public final class b extends h {

    /* renamed from: b, reason: collision with root package name */
    public long f365970b;

    /* renamed from: c, reason: collision with root package name */
    public String f365971c = "";

    @Override // rn0.h
    public h a() {
        b bVar = new b();
        bVar.f365970b = this.f365970b;
        bVar.f365971c = this.f365971c;
        return bVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, g gVar, int i16, int i17) {
    }

    @Override // rn0.h
    public void d(Map values, q content) {
        o.g(values, "values");
        o.g(content, "content");
        if (content.f347435i == 6) {
            this.f365970b = x8.U((String) values.get(".msg.appmsg.appattach.overwrite_newmsgid"), 0L);
            String str = (String) values.get(".msg.appmsg.appattach.fileuploadtoken");
            if (str == null) {
                str = "";
            }
            this.f365971c = str;
        }
    }

    public final String f() {
        return this.f365971c;
    }

    public final long g() {
        return this.f365970b;
    }
}
