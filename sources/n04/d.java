package n04;

import android.graphics.Rect;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;

/* loaded from: classes4.dex */
public interface d {
    void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16);

    void e();

    Rect getDisplayRect();

    void pause();

    void stop();
}
