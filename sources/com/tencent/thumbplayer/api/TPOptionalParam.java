package com.tencent.thumbplayer.api;

import com.tencent.thumbplayer.adapter.strategy.utils.TPNativeKeyMapUtil;
import com.tencent.thumbplayer.api.TPCommonEnum;

/* loaded from: classes14.dex */
public class TPOptionalParam {
    public static final int TP_OPTIONAL_PARAM_TYPE_BOOLEAN = 1;
    public static final int TP_OPTIONAL_PARAM_TYPE_FLOAT = 6;
    public static final int TP_OPTIONAL_PARAM_TYPE_INT = 8;
    public static final int TP_OPTIONAL_PARAM_TYPE_LONG = 2;
    public static final int TP_OPTIONAL_PARAM_TYPE_OBJECT = 7;
    public static final int TP_OPTIONAL_PARAM_TYPE_QUEUE_INT = 4;
    public static final int TP_OPTIONAL_PARAM_TYPE_QUEUE_STRING = 5;
    public static final int TP_OPTIONAL_PARAM_TYPE_STRING = 3;
    public static final int TP_OPTIONAL_PARAM_TYPE_UNKNOWN = -1;

    @TPCommonEnum.TPOptionalId
    private int key;
    private OptionalParamBoolean paramBoolean;
    private OptionalParamFloat paramFloat;
    private OptionalParamInt paramInt;
    private OptionalParamLong paramLong;
    private OptionalParamObject paramObject;
    private OptionalParamQueueInt paramQueueInt;
    private OptionalParamQueueString paramQueueString;
    private OptionalParamString paramString;
    private int paramType = -1;

    public static class OptionalParamBoolean {
        public boolean value;
    }

    public static class OptionalParamFloat {
        public float param1;
        public float param2;
        public float value;
    }

    public static class OptionalParamInt {
        public int value;
    }

    public static class OptionalParamLong {
        public long param1;
        public long param2;
        public long value;
    }

    public static class OptionalParamObject {
        public Object objectValue;
    }

    public static class OptionalParamQueueInt {
        public int[] queueValue;
    }

    public static class OptionalParamQueueString {
        public String[] queueValue;
    }

    public static class OptionalParamString {
        public String param1;
        public String param2;
        public String value;
    }

    public TPOptionalParam buildBoolean(@TPCommonEnum.TPOptionalId int i16, boolean z16) {
        this.paramType = 1;
        this.key = i16;
        OptionalParamBoolean optionalParamBoolean = new OptionalParamBoolean();
        this.paramBoolean = optionalParamBoolean;
        optionalParamBoolean.value = z16;
        return this;
    }

    public TPOptionalParam buildFloat(@TPCommonEnum.TPOptionalId int i16, float f16) {
        this.paramType = 6;
        this.key = i16;
        OptionalParamFloat optionalParamFloat = new OptionalParamFloat();
        this.paramFloat = optionalParamFloat;
        optionalParamFloat.value = f16;
        return this;
    }

    public TPOptionalParam buildInt(@TPCommonEnum.TPOptionalId int i16, int i17) {
        this.paramType = 8;
        this.key = i16;
        OptionalParamInt optionalParamInt = new OptionalParamInt();
        this.paramInt = optionalParamInt;
        optionalParamInt.value = i17;
        return this;
    }

    public TPOptionalParam buildLong(@TPCommonEnum.TPOptionalId int i16, long j16) {
        this.paramType = 2;
        this.key = i16;
        OptionalParamLong optionalParamLong = new OptionalParamLong();
        this.paramLong = optionalParamLong;
        optionalParamLong.value = j16;
        return this;
    }

    public TPOptionalParam buildObject(int i16, Object obj) {
        this.paramType = 7;
        this.key = i16;
        OptionalParamObject optionalParamObject = new OptionalParamObject();
        this.paramObject = optionalParamObject;
        optionalParamObject.objectValue = obj;
        return this;
    }

    public TPOptionalParam buildQueueInt(@TPCommonEnum.TPOptionalId int i16, int[] iArr) {
        this.paramType = 4;
        this.key = i16;
        OptionalParamQueueInt optionalParamQueueInt = new OptionalParamQueueInt();
        this.paramQueueInt = optionalParamQueueInt;
        optionalParamQueueInt.queueValue = iArr;
        return this;
    }

    public TPOptionalParam buildQueueString(@TPCommonEnum.TPOptionalId int i16, String[] strArr) {
        this.paramType = 5;
        this.key = i16;
        OptionalParamQueueString optionalParamQueueString = new OptionalParamQueueString();
        this.paramQueueString = optionalParamQueueString;
        optionalParamQueueString.queueValue = strArr;
        return this;
    }

    public TPOptionalParam buildString(@TPCommonEnum.TPOptionalId int i16, String str) {
        this.paramType = 3;
        this.key = i16;
        OptionalParamString optionalParamString = new OptionalParamString();
        this.paramString = optionalParamString;
        optionalParamString.value = str;
        return this;
    }

    @TPCommonEnum.TPOptionalId
    public int getKey() {
        return this.key;
    }

    public OptionalParamBoolean getParamBoolean() {
        return this.paramBoolean;
    }

    public OptionalParamFloat getParamFloat() {
        return this.paramFloat;
    }

    public OptionalParamInt getParamInt() {
        return this.paramInt;
    }

    public OptionalParamLong getParamLong() {
        return this.paramLong;
    }

    public OptionalParamObject getParamObject() {
        return this.paramObject;
    }

    public OptionalParamQueueInt getParamQueueInt() {
        return this.paramQueueInt;
    }

    public OptionalParamQueueString getParamQueueString() {
        return this.paramQueueString;
    }

    public OptionalParamString getParamString() {
        return this.paramString;
    }

    public int getParamType() {
        return this.paramType;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        switch (this.paramType) {
            case 1:
                sb6.append("type:long, key:");
                sb6.append(this.key);
                sb6.append(", \nname:");
                sb6.append(TPNativeKeyMapUtil.getOptionalIdName(this.key));
                sb6.append(", value:");
                sb6.append(this.paramBoolean.value);
                break;
            case 2:
                sb6.append("type:long, key:");
                sb6.append(this.key);
                sb6.append(", \nname:");
                sb6.append(TPNativeKeyMapUtil.getOptionalIdName(this.key));
                sb6.append(", value:");
                sb6.append(this.paramLong.value);
                sb6.append(", param1:");
                sb6.append(this.paramLong.param1);
                sb6.append(", param2:");
                sb6.append(this.paramLong.param2);
                break;
            case 3:
                sb6.append("type:string, key:");
                sb6.append(this.key);
                sb6.append(", \nname:");
                sb6.append(TPNativeKeyMapUtil.getOptionalIdName(this.key));
                sb6.append(", value:");
                sb6.append(this.paramString.value);
                sb6.append(", param1:");
                sb6.append(this.paramString.param1);
                sb6.append(", param2:");
                sb6.append(this.paramString.param2);
                break;
            case 4:
                sb6.append("type:quint_int, key:");
                sb6.append(this.key);
                sb6.append(", \nname:");
                sb6.append(TPNativeKeyMapUtil.getOptionalIdName(this.key));
                sb6.append(", value:");
                int[] iArr = this.paramQueueInt.queueValue;
                if (iArr != null) {
                    int length = iArr.length;
                    while (i16 < length) {
                        sb6.append(iArr[i16]);
                        sb6.append(", ");
                        i16++;
                    }
                    break;
                }
                break;
            case 5:
                sb6.append("type:quint_string, key:");
                sb6.append(this.key);
                sb6.append(", \nname:");
                sb6.append(TPNativeKeyMapUtil.getOptionalIdName(this.key));
                sb6.append(", value:");
                String[] strArr = this.paramQueueString.queueValue;
                if (strArr != null) {
                    int length2 = strArr.length;
                    while (i16 < length2) {
                        sb6.append(strArr[i16]);
                        sb6.append(", ");
                        i16++;
                    }
                    break;
                }
                break;
            case 6:
                sb6.append("type:float, key:");
                sb6.append(this.key);
                sb6.append(", \nname:");
                sb6.append(TPNativeKeyMapUtil.getOptionalIdName(this.key));
                sb6.append(", value:");
                sb6.append(this.paramFloat.value);
                sb6.append(", param1:");
                sb6.append(this.paramFloat.param1);
                sb6.append(", param2:");
                sb6.append(this.paramFloat.param2);
                break;
            case 7:
                sb6.append("type:object, key:");
                sb6.append(this.key);
                sb6.append(", \nname:");
                sb6.append(TPNativeKeyMapUtil.getOptionalIdName(this.key));
                sb6.append(", value:");
                sb6.append(this.paramObject.objectValue);
                break;
            case 8:
                sb6.append("type:int, key:" + this.key + ", value:" + this.paramInt.value);
                break;
            default:
                sb6.append("type:unknown");
                break;
        }
        return sb6.toString();
    }

    public TPOptionalParam buildFloat(@TPCommonEnum.TPOptionalId int i16, float f16, float f17, float f18) {
        this.paramType = 6;
        this.key = i16;
        OptionalParamFloat optionalParamFloat = new OptionalParamFloat();
        this.paramFloat = optionalParamFloat;
        optionalParamFloat.value = f16;
        optionalParamFloat.param1 = f17;
        optionalParamFloat.param2 = f18;
        return this;
    }

    public TPOptionalParam buildLong(@TPCommonEnum.TPOptionalId int i16, long j16, long j17, long j18) {
        this.paramType = 2;
        this.key = i16;
        OptionalParamLong optionalParamLong = new OptionalParamLong();
        this.paramLong = optionalParamLong;
        optionalParamLong.value = j16;
        optionalParamLong.param1 = j17;
        optionalParamLong.param2 = j18;
        return this;
    }

    public TPOptionalParam buildString(@TPCommonEnum.TPOptionalId int i16, String str, String str2, String str3) {
        this.paramType = 3;
        this.key = i16;
        OptionalParamString optionalParamString = new OptionalParamString();
        this.paramString = optionalParamString;
        optionalParamString.value = str;
        optionalParamString.param1 = str2;
        optionalParamString.param2 = str3;
        return this;
    }
}
