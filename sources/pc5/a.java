package pc5;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes11.dex */
public final class a extends JceStruct {

    /* renamed from: g, reason: collision with root package name */
    public static final c f326564g = new c();

    /* renamed from: h, reason: collision with root package name */
    public static final ArrayList f326565h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f326566i;

    /* renamed from: d, reason: collision with root package name */
    public c f326567d = null;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f326568e = null;

    /* renamed from: f, reason: collision with root package name */
    public d f326569f = null;

    static {
        ArrayList arrayList = new ArrayList();
        f326565h = arrayList;
        arrayList.add(new b());
        f326566i = new d();
    }

    @Override // com.qq.taf.jce.JceStruct
    public JceStruct newInit() {
        return new a();
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.f326567d = (c) jceInputStream.read((JceStruct) f326564g, 0, false);
        this.f326568e = (ArrayList) jceInputStream.read((JceInputStream) f326565h, 1, false);
        this.f326569f = (d) jceInputStream.read((JceStruct) f326566i, 2, false);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) throws UnsupportedEncodingException {
        c cVar = this.f326567d;
        if (cVar != null) {
            jceOutputStream.write((JceStruct) cVar, 0);
        }
        ArrayList arrayList = this.f326568e;
        if (arrayList != null) {
            jceOutputStream.write((Collection) arrayList, 1);
        }
        d dVar = this.f326569f;
        if (dVar != null) {
            jceOutputStream.write((JceStruct) dVar, 2);
        }
    }
}
