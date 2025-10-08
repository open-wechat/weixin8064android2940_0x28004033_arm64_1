package kv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: classes8.dex */
public abstract class y {
    public static String a(Context context, int i16) throws IOException {
        SnsMethodCalculate.markStartTimeMs("readRawTextFile", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(i16)));
        StringBuilder sb6 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb6.append(line);
                    sb6.append("\n");
                }
            } catch (Exception unused) {
            }
            try {
                break;
            } catch (IOException unused2) {
            }
        }
        bufferedReader.close();
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("readRawTextFile", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
        return string;
    }

    public static String b(r6 r6Var) throws IOException {
        InputStream inputStreamD;
        SnsMethodCalculate.markStartTimeMs("readRawTextFile", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
        try {
            inputStreamD = w6.D(r6Var);
        } catch (FileNotFoundException unused) {
            inputStreamD = null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamD));
        StringBuilder sb6 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb6.append(line);
                    sb6.append("\n");
                }
            } catch (Exception unused2) {
            }
            try {
                break;
            } catch (IOException unused3) {
            }
        }
        bufferedReader.close();
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("readRawTextFile", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.OpenGLUtils");
        return string;
    }
}
