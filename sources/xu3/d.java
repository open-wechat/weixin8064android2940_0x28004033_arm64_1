package xu3;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import pw3.x0;
import rg0.j1;
import uq3.g0;

/* loaded from: classes4.dex */
public class d implements yv3.a {

    /* renamed from: e, reason: collision with root package name */
    public static final Map f427708e = new ArrayMap();

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f427709f = {0, 1, 2};

    /* renamed from: a, reason: collision with root package name */
    public String f427710a;

    /* renamed from: b, reason: collision with root package name */
    public g0 f427711b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f427712c = f427709f;

    /* renamed from: d, reason: collision with root package name */
    public String f427713d;

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("ensureUin", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        if (TextUtils.isEmpty(this.f427713d)) {
            this.f427713d = j1.b().j();
        }
        String str = this.f427713d;
        SnsMethodCalculate.markEndTimeMs("ensureUin", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        return str;
    }

    public int b() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        try {
            g0 g0Var = this.f427711b;
            if (g0Var == null) {
                SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                return 0;
            }
            List list = g0Var.f374912e;
            if (list == null) {
                SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                return 0;
            }
            int iMin = Math.min(((ArrayList) list).size(), 3);
            SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
            return iMin;
        } catch (Throwable unused) {
            m2.s("SnsAd.Participants", "getItemCount error ", null);
            SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
            return 0;
        }
    }

    public void c(StackUpLayout stackUpLayout, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("injectAdapter", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        try {
            d(stackUpLayout, snsInfo);
        } catch (Throwable th6) {
            m2.s("SnsAd.Participants", "injectAdapter error " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("injectAdapter", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
    }

    public final void d(StackUpLayout stackUpLayout, SnsInfo snsInfo) {
        g0 g0Var;
        int iNextInt;
        int iNextInt2;
        int i16;
        SnsMethodCalculate.markStartTimeMs("injectAdapterInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        if (stackUpLayout == null || snsInfo == null) {
            m2.s("SnsAd.Participants", "the input layout or sns information is null!!", null);
            SnsMethodCalculate.markEndTimeMs("injectAdapterInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
            return;
        }
        String strV = x0.V(snsInfo);
        if (TextUtils.isEmpty(strV) || strV.equals(this.f427710a)) {
            m2.s("SnsAd.Participants", "the sns id is empty or same as last one!!", null);
            SnsMethodCalculate.markEndTimeMs("injectAdapterInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getTopicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        if (snsInfo.getAdXml() == null) {
            m2.s("SnsAd.Participants", "the sns info or ad xml is null!!", null);
            SnsMethodCalculate.markEndTimeMs("getTopicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
            g0Var = null;
        } else {
            g0Var = snsInfo.getAdXml().adFinderTopicInfo;
            SnsMethodCalculate.markEndTimeMs("getTopicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        }
        if (g0Var == null) {
            m2.s("SnsAd.Participants", "i think you are crazy!!!! Why is the topic-info null?", null);
            SnsMethodCalculate.markEndTimeMs("injectAdapterInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
            return;
        }
        this.f427710a = strV;
        this.f427711b = g0Var;
        List list = g0Var.f374912e;
        int size = list == null ? 0 : ((ArrayList) list).size();
        a();
        String strA = a();
        SnsMethodCalculate.markStartTimeMs("getRandomIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        boolean zIsEmpty = TextUtils.isEmpty(strV);
        int[] iArr = f427709f;
        if (zIsEmpty || TextUtils.isEmpty(strA) || size < 3) {
            SnsMethodCalculate.markEndTimeMs("getRandomIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        } else {
            ArrayMap arrayMap = (ArrayMap) f427708e;
            int[] iArr2 = (int[]) arrayMap.get(strV);
            SnsMethodCalculate.markStartTimeMs("isEmpty", "com.tencent.mm.plugin.sns.ad.utils.CollectionUtils");
            int i17 = 1;
            boolean z16 = iArr2 == null || iArr2.length == 0;
            SnsMethodCalculate.markEndTimeMs("isEmpty", "com.tencent.mm.plugin.sns.ad.utils.CollectionUtils");
            if (z16) {
                String str = strV + strA + size;
                SnsMethodCalculate.markStartTimeMs("randomIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                if (str == null || size <= 0) {
                    SnsMethodCalculate.markEndTimeMs("randomIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                } else {
                    Random random = new Random(str.hashCode());
                    int iNextInt3 = random.nextInt(size);
                    int i18 = 0;
                    do {
                        iNextInt = random.nextInt(size);
                        i18++;
                        if (iNextInt3 != iNextInt) {
                            break;
                        }
                    } while (i18 < 3);
                    if (i18 >= 3) {
                        iNextInt = (iNextInt3 + 1) % size;
                    }
                    int i19 = 0;
                    while (true) {
                        iNextInt2 = random.nextInt(size);
                        i19 += i17;
                        if (iNextInt2 != iNextInt && iNextInt2 != iNextInt3) {
                            i16 = 3;
                            break;
                        }
                        i16 = 3;
                        if (i19 >= 3) {
                            break;
                        } else {
                            i17 = 1;
                        }
                    }
                    if (i19 >= i16) {
                        iNextInt2 = (iNextInt + 1) % size;
                    }
                    if (iNextInt3 == iNextInt || iNextInt3 == iNextInt2 || iNextInt == iNextInt2) {
                        SnsMethodCalculate.markEndTimeMs("randomIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                    } else {
                        iArr = new int[]{iNextInt3, iNextInt, iNextInt2};
                        SnsMethodCalculate.markEndTimeMs("randomIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
                    }
                }
                arrayMap.put(strV, iArr);
            } else {
                iArr = iArr2;
            }
            SnsMethodCalculate.markEndTimeMs("getRandomIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
        }
        this.f427712c = iArr;
        stackUpLayout.setAdapter(this);
        SnsMethodCalculate.markEndTimeMs("injectAdapterInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardParticipantsHelper");
    }
}
