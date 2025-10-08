package org.chromium.base.metrics;

import com.google.errorprone.annotations.DoNotMock;
import java.util.List;
import org.chromium.base.Callback;

@DoNotMock("Use HistogramWatcher for histograms or UserActionTester for user actions instead.")
/* loaded from: classes14.dex */
public interface UmaRecorder {
    void addUserActionCallbackForTesting(Callback<String> callback);

    List<HistogramBucket> getHistogramSamplesForTesting(String str);

    int getHistogramTotalCountForTesting(String str);

    int getHistogramValueCountForTesting(String str, int i16);

    void recordBooleanHistogram(String str, boolean z16);

    void recordExponentialHistogram(String str, int i16, int i17, int i18, int i19);

    void recordLinearHistogram(String str, int i16, int i17, int i18, int i19);

    void recordSparseHistogram(String str, int i16);

    void recordUserAction(String str, long j16);

    void removeUserActionCallbackForTesting(Callback<String> callback);
}
