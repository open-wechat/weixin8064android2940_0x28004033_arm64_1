package com.tencent.qqmusic.mediaplayer.perf;

import com.tencent.qqmusic.mediaplayer.AudioInformation;
import com.tencent.qqmusic.mediaplayer.perf.PerformanceTracer;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public class Reporters {
    public static PerformanceTracer.Visitor detail(final AudioInformation audioInformation, final Map<String, String> map) {
        return new PerformanceTracer.Visitor() { // from class: com.tencent.qqmusic.mediaplayer.perf.Reporters.1
            @Override // com.tencent.qqmusic.mediaplayer.perf.PerformanceTracer.Visitor
            public void visitSpeedCheck(List<PerformanceTracer.SpeedCheck> list, PerformanceTracer.OverallInfo overallInfo) {
                long jRound = Math.round(overallInfo.totalPcmToBePlayed / overallInfo.timeCostInMs);
                double playSample = ((audioInformation.getPlaySample() * audioInformation.getChannels()) * (audioInformation.getBitDepth() != 1 ? 2 : 1)) / 1000.0d;
                StringBuilder sb6 = new StringBuilder("\n============== Info start ==============\n");
                sb6.append("\u5a92\u4f53\u6587\u4ef6\u4fe1\u606f:\n\t\u64ad\u653e\u65f6\u95f4: ");
                sb6.append(new Date().toString());
                sb6.append("\n\t\u97f3\u9891\u7c7b\u578b: ");
                sb6.append(audioInformation.getAudioType().toString());
                sb6.append("\n\t\u6587\u4ef6\u91c7\u6837\u7387: ");
                sb6.append(audioInformation.getSampleRate());
                sb6.append("\n\t\u64ad\u653e\u91c7\u6837\u7387: ");
                sb6.append(audioInformation.getPlaySample());
                sb6.append("\n\t\u4f4d\u6df1: ");
                sb6.append(audioInformation.getBitDepth());
                sb6.append("\n\t\u58f0\u9053\u6570: ");
                sb6.append(audioInformation.getChannels());
                sb6.append("\n\t\u65f6\u957f: ");
                sb6.append(audioInformation.getDuration());
                sb6.append("\n\n\u6574\u4f53\u6027\u80fd\n\t\u603b\u8017\u65f6 (ms): ");
                sb6.append(overallInfo.timeCostInMs);
                sb6.append("\n\t\u64ad\u653ePCM\u6570\u636e\u91cf (byte): ");
                sb6.append(overallInfo.totalPcmToBePlayed);
                sb6.append("\n\t\u603b\u901f\u5ea6 (byte/ms): ");
                sb6.append(jRound);
                sb6.append(" (");
                sb6.append(Math.round(jRound / playSample));
                sb6.append(" \u500d\u4e8e\u6700\u4f4e\u8981\u6c42\u901f\u5ea6)\n\t\u6700\u4f4e\u8981\u6c42\u901f\u5ea6 (byte/ms): ");
                sb6.append(playSample);
                sb6.append("\n\n\u989d\u5916\u4fe1\u606f:");
                for (Map.Entry entry : map.entrySet()) {
                    sb6.append("\n\t");
                    sb6.append((String) entry.getKey());
                    sb6.append(": ");
                    sb6.append((String) entry.getValue());
                }
                sb6.append("\n");
                Reporters.generateDetailedPerformance(list, sb6, overallInfo.timeCostInMs);
                sb6.append("============== Info end ==============");
                Logger.i("PERFORMANCE", sb6.toString());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void generateDetailedPerformance(List<PerformanceTracer.SpeedCheck> list, StringBuilder sb6, long j16) {
        sb6.append("\n\u8be6\u7ec6\u6027\u80fd\u6570\u636e:\n");
        sb6.append(String.format(Locale.getDefault(), "\t%15s%15s%15s%15s%15s", "\u540d\u79f0", "\u5e73\u5747\u901f\u5ea6(byte/ms)", "\u8017\u65f6(ms)", "\u6570\u636e\u91cf(byte)", "\u5360\u603b\u8017\u65f6\u6bd4"));
        for (PerformanceTracer.SpeedCheck speedCheck : list) {
            sb6.append("\n");
            sb6.append(String.format(Locale.getDefault(), "\t%15s%15.0f%15d%15d%13.2f", speedCheck.getName(), Double.valueOf(speedCheck.getAvg()), Long.valueOf(speedCheck.getTotalTimeMs()), Long.valueOf(speedCheck.getTotalBufferLength()), Double.valueOf(speedCheck.getTotalTimeMs() / j16)));
        }
        sb6.append("\n");
    }
}
