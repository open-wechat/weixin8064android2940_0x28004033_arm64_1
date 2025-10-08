package com.tencent.mm.plugin.downloader_app.model;

import android.text.Layout;
import android.text.TextPaint;
import android.widget.TextView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextView f91903d;

    /* renamed from: e */
    public final /* synthetic */ BallInfo f91904e;

    /* renamed from: f */
    public final /* synthetic */ f0 f91905f;

    public e0(f0 f0Var, TextView textView, BallInfo ballInfo) {
        this.f91905f = f0Var;
        this.f91903d = textView;
        this.f91904e = ballInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.GameDownloadFloatBallHelper", "onBallNameTextViewSet", null);
        TextView textView = this.f91903d;
        Layout layout = textView.getLayout();
        if (layout == null) {
            m2.e("MicroMsg.GameDownloadFloatBallHelper", "onBallNameTextViewSet layout null", null);
            return;
        }
        int lineCount = layout.getLineCount();
        if (lineCount <= 0 || layout.getEllipsisCount(lineCount - 1) <= 0) {
            return;
        }
        f0 f0Var = this.f91905f;
        if (f0Var.f91906a.f91920n.size() > 1) {
            m2.j("MicroMsg.GameDownloadFloatBallHelper", "ellipsis", null);
            TextPaint paint = textView.getPaint();
            int lineEnd = layout.getLineEnd(0);
            String str = String.format("...\u7b49%d\u4e2a\u6e38\u620f", Integer.valueOf(f0Var.f91906a.f91920n.size()));
            BallInfo ballInfo = this.f91904e;
            String strSubstring = ballInfo.f87651x.substring(lineEnd);
            int iMeasureText = (int) paint.measureText(".");
            int iMeasureText2 = (int) paint.measureText(strSubstring);
            int iMeasureText3 = (int) paint.measureText(str);
            while (iMeasureText2 + iMeasureText3 + (iMeasureText * 3) > layout.getEllipsizedWidth() && strSubstring.length() > 0) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                iMeasureText2 = (int) paint.measureText(strSubstring);
            }
            f0Var.f91906a.b2(ballInfo.f87651x.substring(0, lineEnd) + strSubstring + str);
        }
    }
}
