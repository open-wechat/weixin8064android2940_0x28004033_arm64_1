package b02;

import android.database.Cursor;
import wq4.jm0;
import wq4.tl0;

/* loaded from: classes9.dex */
public class e {

    /* renamed from: a */
    public long f10546a;

    /* renamed from: b */
    public int f10547b;

    /* renamed from: c */
    public long f10548c;

    /* renamed from: d */
    public String f10549d;

    /* renamed from: e */
    public tl0 f10550e;

    /* renamed from: f */
    public jm0 f10551f;

    public e(i iVar, b bVar) {
    }

    public void a(Cursor cursor) {
        this.f10546a = cursor.getLong(0);
        this.f10547b = cursor.getInt(1);
        this.f10548c = cursor.getLong(2);
        this.f10549d = cursor.getString(3);
        byte[] blob = cursor.getBlob(4);
        if (blob == null || blob.length == 0) {
            this.f10550e = new tl0();
        } else {
            this.f10550e = (tl0) new tl0().parseFrom(blob);
        }
        byte[] blob2 = cursor.getBlob(5);
        if (blob2 == null || blob2.length == 0) {
            this.f10551f = null;
        } else {
            this.f10551f = (jm0) new jm0().parseFrom(blob2);
        }
    }
}
