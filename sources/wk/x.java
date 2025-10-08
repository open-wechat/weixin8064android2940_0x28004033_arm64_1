package wk;

import android.media.AudioRecord;
import java.util.Arrays;

/* loaded from: classes13.dex */
public class x implements AudioRecord.OnRecordPositionUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ y f392701a;

    public x(y yVar) {
        this.f392701a = yVar;
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onMarkerReached(AudioRecord audioRecord) {
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onPeriodicNotification(AudioRecord audioRecord) {
        y yVar = this.f392701a;
        yVar.getClass();
        AudioRecord audioRecord2 = yVar.f392703d;
        if (audioRecord2 != null) {
            if (yVar.f392707h || yVar.f392706g == null) {
                yVar.f392706g = new byte[yVar.f392709j];
            }
            int length = audioRecord2.read(yVar.f392706g, 0, yVar.f392709j);
            e0 e0Var = yVar.f392572a;
            if (e0Var != null) {
                ((u) e0Var).a(length, yVar.f392706g);
            }
            byte[] bArr = yVar.f392706g;
            if (length > bArr.length) {
                length = bArr.length;
            }
            if (yVar.f392710k && length > 0) {
                Arrays.fill(bArr, 0, length, (byte) 0);
            }
            c cVar = yVar.f392705f;
            if (cVar == null || length <= 0) {
                return;
            }
            cVar.b(yVar.f392706g, length);
        }
    }
}
