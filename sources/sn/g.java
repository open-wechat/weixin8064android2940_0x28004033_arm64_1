package sn;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import eo.h;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class g extends MediaPlayer {
    public g() {
        int iHashCode = hashCode();
        f.f357576g++;
        m2.e("MicroMsg.MMAudioManager", "mm media player init [%d] mmMpInitCount[%d] mmMpReleaseCount[%d]", Integer.valueOf(iHashCode), Integer.valueOf(f.f357576g), Integer.valueOf(f.f357577h));
        HashMap map = f.f357578i;
        Integer numValueOf = Integer.valueOf(iHashCode);
        boolean z16 = x8.f182599a;
        map.put(numValueOf, c4.b(true));
        f.a();
    }

    @Override // android.media.MediaPlayer
    public void release() {
        super.release();
        int iHashCode = hashCode();
        f.f357577h++;
        m2.e("MicroMsg.MMAudioManager", "mm media player release [%d] mmMpInitCount[%d] mmMpReleaseCount[%d]", Integer.valueOf(iHashCode), Integer.valueOf(f.f357576g), Integer.valueOf(f.f357577h));
        f.f357578i.remove(Integer.valueOf(iHashCode));
    }

    @Override // android.media.MediaPlayer
    public void setDataSource(Context context, Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (h.c(26)) {
            setDataSource(context, uri, null, null);
        } else {
            setDataSource(context, uri, (Map) null);
        }
    }

    @Override // android.media.MediaPlayer
    public void setDataSource(Context context, Uri uri, Map map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (h.c(26)) {
            setDataSource(context, uri, map, null);
            return;
        }
        String scheme = uri.getScheme();
        if (scheme != null && !scheme.equals("file") && !scheme.equals("wcf") && !scheme.equals("assets")) {
            super.setDataSource(context, uri, (Map<String, String>) map);
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorZ = w6.z(uri, "r");
        try {
            setDataSource(parcelFileDescriptorZ.getFileDescriptor());
            parcelFileDescriptorZ.close();
        } catch (Throwable th6) {
            if (parcelFileDescriptorZ != null) {
                try {
                    parcelFileDescriptorZ.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    @Override // android.media.MediaPlayer
    public void setDataSource(Context context, Uri uri, Map map, List list) throws IOException {
        String scheme = uri.getScheme();
        if (scheme != null && !scheme.equals("file") && !scheme.equals("wcf") && !scheme.equals("assets")) {
            super.setDataSource(context, uri, map, list);
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorZ = w6.z(uri, "r");
        try {
            setDataSource(parcelFileDescriptorZ.getFileDescriptor());
            parcelFileDescriptorZ.close();
        } catch (Throwable th6) {
            if (parcelFileDescriptorZ != null) {
                try {
                    parcelFileDescriptorZ.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    @Override // android.media.MediaPlayer
    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            ParcelFileDescriptor parcelFileDescriptorA = w6.A(z7.a(str), null, "r");
            try {
                setDataSource(parcelFileDescriptorA.getFileDescriptor());
                parcelFileDescriptorA.close();
            } finally {
            }
        } catch (FileNotFoundException e16) {
            m2.s("MicroMsg.MediaPlayerWrapper", "Cannot find path: " + str + ", " + e16.getMessage(), null);
            super.setDataSource(str);
        }
    }
}
