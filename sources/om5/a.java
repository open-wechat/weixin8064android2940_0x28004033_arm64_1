package om5;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class a extends f {
    public a() {
        super(new ByteArrayOutputStream());
    }

    @Override // om5.f
    public InputStream b() {
        return new ByteArrayInputStream(((ByteArrayOutputStream) ((FilterOutputStream) this).out).toByteArray());
    }
}
