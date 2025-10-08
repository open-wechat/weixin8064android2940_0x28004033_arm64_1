package pl3;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class j4 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f328244d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f328245e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328244d = oh5.h.a(i4.f328239d);
        this.f328245e = oh5.h.a(new h4(this));
        oh5.h.a(b4.f328165d);
    }

    public final String I3(long j16, long j17) {
        if (j17 <= 0) {
            return "0%";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append((int) ((j16 / j17) * 100));
        sb6.append('%');
        return sb6.toString();
    }

    public final String J3(int i16) {
        if (i16 <= 0) {
            return "0 B";
        }
        double d16 = i16;
        int iLog10 = (int) (Math.log10(d16) / Math.log10(1024.0d));
        String str = String.format("%.2f %s", Arrays.copyOf(new Object[]{Double.valueOf(d16 / Math.pow(1024.0d, iLog10)), new String[]{"B", "KB", "MB", "GB", "TB"}[iLog10]}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    public final int K3(String str) throws IOException, IllegalArgumentException {
        Integer numG;
        if (str == null || str.length() == 0) {
            return -1;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(20);
            mediaMetadataRetriever.release();
            if (strExtractMetadata == null || (numG = wk5.h0.g(strExtractMetadata)) == null) {
                return 0;
            }
            return numG.intValue();
        } catch (Exception unused) {
            return -1;
        }
    }

    public final hl.j2 L3() {
        return (hl.j2) ((oh5.n) this.f328245e).getValue();
    }

    public final hb0.u0 M3() {
        return (hb0.u0) ((oh5.n) this.f328244d).getValue();
    }

    public final boolean N3(String str) throws IOException {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(str);
            int trackCount = mediaExtractor.getTrackCount();
            for (int i16 = 0; i16 < trackCount; i16++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i16);
                kotlin.jvm.internal.o.f(trackFormat, "getTrackFormat(...)");
                String string = trackFormat.getString("mime");
                if (string != null && wk5.n0.y(string, "hevc", false)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(com.tencent.mm.storage.i8 r27) {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pl3.j4.O3(com.tencent.mm.storage.i8):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.eav;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u89c6\u9891\u6d88\u606f\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new c4(this));
        }
        long longExtra = getIntent().getLongExtra("Chat_Msg_Id", 0L);
        i8 i8VarN = sn0.g0.U0.n(getIntent().getStringExtra("Chat_User"), longExtra);
        if (i8VarN == null) {
            return;
        }
        O3(i8VarN);
    }
}
