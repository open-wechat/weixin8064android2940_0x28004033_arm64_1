package fs1;

import java.io.BufferedInputStream;
import java.io.IOException;

/* loaded from: classes14.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final BufferedInputStream f233005a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f233006b = new StringBuilder();

    /* renamed from: c, reason: collision with root package name */
    public final j f233007c = new j();

    public c(BufferedInputStream bufferedInputStream) {
        this.f233005a = bufferedInputStream;
    }

    public String a() throws IOException {
        while (true) {
            int i16 = this.f233005a.read();
            if (i16 < 0) {
                return null;
            }
            char c16 = (char) i16;
            j jVar = this.f233007c;
            int i17 = jVar.f233018a;
            if (i17 != 1) {
                if (i17 != 2) {
                    if (i17 != 3) {
                        throw new IllegalArgumentException("Unknown state: " + jVar.f233018a);
                    }
                    if (c16 == '\r') {
                        jVar.f233018a = 2;
                    } else {
                        jVar.f233018a = 1;
                    }
                } else if (c16 == '\n') {
                    jVar.f233018a = 3;
                } else {
                    jVar.f233018a = 1;
                }
            } else if (c16 == '\r') {
                jVar.f233018a = 2;
            }
            int i18 = jVar.f233018a;
            StringBuilder sb6 = this.f233006b;
            if (i18 == 1) {
                sb6.append(c16);
            } else if (i18 == 3) {
                String string = sb6.toString();
                sb6.setLength(0);
                return string;
            }
        }
    }
}
