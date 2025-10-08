package eo;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes11.dex */
public final class v extends Inflater {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f222352a = true;

    @Override // java.util.zip.Inflater
    public boolean finished() {
        if (!f222352a || getRemaining() > 0) {
            return super.finished();
        }
        return true;
    }

    @Override // java.util.zip.Inflater
    public int inflate(byte[] bArr, int i16, int i17) throws DataFormatException {
        int iInflate = super.inflate(bArr, i16, i17);
        if (!f222352a || iInflate > 0) {
            return iInflate;
        }
        throw new IllegalStateException("InflateNothing: needsInput=" + needsInput() + ", needsDictionary=" + needsDictionary() + ", remaining=" + getRemaining() + ", totalIn=" + getTotalIn() + ", totalOut=" + getTotalOut() + "");
    }
}
