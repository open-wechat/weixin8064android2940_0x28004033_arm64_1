package wx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.Writer;

/* loaded from: classes8.dex */
public class m extends Writer {

    /* renamed from: d, reason: collision with root package name */
    public final StringBuilder f418016d = new StringBuilder();

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("flushBuilder", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$LogWriter");
        StringBuilder sb6 = this.f418016d;
        if (sb6.length() > 0) {
            sb6.toString();
            sb6.delete(0, sb6.length());
        }
        SnsMethodCalculate.markEndTimeMs("flushBuilder", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$LogWriter");
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SnsMethodCalculate.markStartTimeMs("close", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$LogWriter");
        a();
        SnsMethodCalculate.markEndTimeMs("close", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$LogWriter");
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        SnsMethodCalculate.markStartTimeMs("flush", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$LogWriter");
        a();
        SnsMethodCalculate.markEndTimeMs("flush", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$LogWriter");
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("write", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$LogWriter");
        for (int i18 = 0; i18 < i17; i18++) {
            char c16 = cArr[i16 + i18];
            if (c16 == '\n') {
                a();
            } else {
                this.f418016d.append(c16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("write", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.GLTextureView$LogWriter");
    }
}
