package fo;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.stubs.logger.Log;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes10.dex */
public class d extends MediaMetadataRetriever {
    @Override // android.media.MediaMetadataRetriever
    public void setDataSource(String str, Map map) throws IOException, IllegalArgumentException {
        String scheme = Uri.parse(str).getScheme();
        if (scheme == null || scheme.equals("file") || scheme.equals("wcf") || scheme.equals("assets")) {
            try {
                ParcelFileDescriptor parcelFileDescriptorA = w6.A(z7.a(str), null, "r");
                try {
                    setDataSource(parcelFileDescriptorA.getFileDescriptor());
                    parcelFileDescriptorA.close();
                    return;
                } finally {
                }
            } catch (IOException e16) {
                Log.w("MicroMsg.VFSMediaMetadataRetriever", "Cannot open URI: " + str + ", " + e16.getMessage());
            }
        }
        super.setDataSource(str, (Map<String, String>) map);
    }

    @Override // android.media.MediaMetadataRetriever
    public void setDataSource(Context context, Uri uri) throws SecurityException, IOException, IllegalArgumentException {
        String scheme = uri.getScheme();
        if (scheme == null || scheme.equals("file") || scheme.equals("wcf") || scheme.equals("assets")) {
            try {
                ParcelFileDescriptor parcelFileDescriptorZ = w6.z(uri, "r");
                try {
                    setDataSource(parcelFileDescriptorZ.getFileDescriptor());
                    parcelFileDescriptorZ.close();
                    return;
                } finally {
                }
            } catch (IOException e16) {
                Log.w("MicroMsg.VFSMediaMetadataRetriever", "Cannot open URI: " + uri + ", " + e16.getMessage());
            }
        }
        super.setDataSource(context, uri);
    }

    @Override // android.media.MediaMetadataRetriever
    public void setDataSource(String str) {
        try {
            ParcelFileDescriptor parcelFileDescriptorA = w6.A(z7.a(str), null, "r");
            try {
                setDataSource(parcelFileDescriptorA.getFileDescriptor());
                parcelFileDescriptorA.close();
            } finally {
            }
        } catch (IOException e16) {
            Log.w("MicroMsg.VFSMediaMetadataRetriever", "Cannot find path: " + str + ", " + e16.getMessage());
            super.setDataSource(str);
        }
    }
}
