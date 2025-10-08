package pf;

import com.google.protobuf.b4;
import com.google.protobuf.f7;
import com.google.protobuf.g4;
import com.google.protobuf.g7;
import com.google.protobuf.j6;
import com.google.protobuf.j9;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.wa;
import java.util.List;

/* loaded from: classes14.dex */
public final class h extends q5 implements j {
    private int bitField0_;
    private Object errorCode_;
    private Object errorMessage_;
    private g7 expands_;
    private g7 keys_;
    private Object name_;
    private long timeStamp_;
    private g7 values_;

    private h() {
        super(null);
        this.name_ = "";
        this.errorCode_ = "";
        this.errorMessage_ = "";
        g7 g7Var = f7.f26702f;
        this.keys_ = g7Var;
        this.values_ = g7Var;
        this.expands_ = g7Var;
        maybeForceBuilderInitialization();
    }

    private void ensureExpandsIsMutable() {
        if ((this.bitField0_ & 32) == 0) {
            this.expands_ = new f7(this.expands_);
            this.bitField0_ |= 32;
        }
    }

    private void ensureKeysIsMutable() {
        if ((this.bitField0_ & 8) == 0) {
            this.keys_ = new f7(this.keys_);
            this.bitField0_ |= 8;
        }
    }

    private void ensureValuesIsMutable() {
        if ((this.bitField0_ & 16) == 0) {
            this.values_ = new f7(this.values_);
            this.bitField0_ |= 16;
        }
    }

    public static final r3 getDescriptor() {
        return y0.f326842a;
    }

    private void maybeForceBuilderInitialization() {
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    public h addAllExpands(Iterable<String> iterable) {
        ensureExpandsIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.expands_);
        onChanged();
        return this;
    }

    public h addAllKeys(Iterable<String> iterable) {
        ensureKeysIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.keys_);
        onChanged();
        return this;
    }

    public h addAllValues(Iterable<String> iterable) {
        ensureValuesIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.values_);
        onChanged();
        return this;
    }

    public h addExpands(String str) {
        str.getClass();
        ensureExpandsIsMutable();
        this.expands_.add(str);
        onChanged();
        return this;
    }

    public h addExpandsBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        ensureExpandsIsMutable();
        this.expands_.i(yVar);
        onChanged();
        return this;
    }

    public h addKeys(String str) {
        str.getClass();
        ensureKeysIsMutable();
        this.keys_.add(str);
        onChanged();
        return this;
    }

    public h addKeysBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        ensureKeysIsMutable();
        this.keys_.i(yVar);
        onChanged();
        return this;
    }

    public h addValues(String str) {
        str.getClass();
        ensureValuesIsMutable();
        this.values_.add(str);
        onChanged();
        return this;
    }

    public h addValuesBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        ensureValuesIsMutable();
        this.values_.i(yVar);
        onChanged();
        return this;
    }

    public h clearErrorCode() {
        this.bitField0_ &= -3;
        this.errorCode_ = i.getDefaultInstance().getErrorCode();
        onChanged();
        return this;
    }

    public h clearErrorMessage() {
        this.bitField0_ &= -5;
        this.errorMessage_ = i.getDefaultInstance().getErrorMessage();
        onChanged();
        return this;
    }

    public h clearExpands() {
        this.expands_ = f7.f26702f;
        this.bitField0_ &= -33;
        onChanged();
        return this;
    }

    public h clearKeys() {
        this.keys_ = f7.f26702f;
        this.bitField0_ &= -9;
        onChanged();
        return this;
    }

    public h clearName() {
        this.bitField0_ &= -2;
        this.name_ = i.getDefaultInstance().getName();
        onChanged();
        return this;
    }

    public h clearTimeStamp() {
        this.bitField0_ &= -65;
        this.timeStamp_ = 0L;
        onChanged();
        return this;
    }

    public h clearValues() {
        this.values_ = f7.f26702f;
        this.bitField0_ &= -17;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326842a;
    }

    @Override // pf.j
    public String getErrorCode() {
        Object obj = this.errorCode_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.errorCode_ = strS;
        }
        return strS;
    }

    @Override // pf.j
    public com.google.protobuf.y getErrorCodeBytes() {
        Object obj = this.errorCode_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.errorCode_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.j
    public String getErrorMessage() {
        Object obj = this.errorMessage_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.errorMessage_ = strS;
        }
        return strS;
    }

    @Override // pf.j
    public com.google.protobuf.y getErrorMessageBytes() {
        Object obj = this.errorMessage_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.errorMessage_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.j
    public String getExpands(int i16) {
        return (String) this.expands_.get(i16);
    }

    @Override // pf.j
    public com.google.protobuf.y getExpandsBytes(int i16) {
        return this.expands_.f(i16);
    }

    @Override // pf.j
    public int getExpandsCount() {
        return this.expands_.size();
    }

    @Override // pf.j
    public String getKeys(int i16) {
        return (String) this.keys_.get(i16);
    }

    @Override // pf.j
    public com.google.protobuf.y getKeysBytes(int i16) {
        return this.keys_.f(i16);
    }

    @Override // pf.j
    public int getKeysCount() {
        return this.keys_.size();
    }

    @Override // pf.j
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.name_ = strS;
        }
        return strS;
    }

    @Override // pf.j
    public com.google.protobuf.y getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.name_ = yVarJ;
        return yVarJ;
    }

    @Override // pf.j
    public long getTimeStamp() {
        return this.timeStamp_;
    }

    @Override // pf.j
    public String getValues(int i16) {
        return (String) this.values_.get(i16);
    }

    @Override // pf.j
    public com.google.protobuf.y getValuesBytes(int i16) {
        return this.values_.f(i16);
    }

    @Override // pf.j
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // pf.j
    public boolean hasErrorCode() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // pf.j
    public boolean hasErrorMessage() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // pf.j
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // pf.j
    public boolean hasTimeStamp() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326843b;
        j6Var.c(i.class, h.class);
        return j6Var;
    }

    public h setErrorCode(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.errorCode_ = str;
        onChanged();
        return this;
    }

    public h setErrorCodeBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 2;
        this.errorCode_ = yVar;
        onChanged();
        return this;
    }

    public h setErrorMessage(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.errorMessage_ = str;
        onChanged();
        return this;
    }

    public h setErrorMessageBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 4;
        this.errorMessage_ = yVar;
        onChanged();
        return this;
    }

    public h setExpands(int i16, String str) {
        str.getClass();
        ensureExpandsIsMutable();
        this.expands_.set(i16, str);
        onChanged();
        return this;
    }

    public h setKeys(int i16, String str) {
        str.getClass();
        ensureKeysIsMutable();
        this.keys_.set(i16, str);
        onChanged();
        return this;
    }

    public h setName(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
        onChanged();
        return this;
    }

    public h setNameBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        this.bitField0_ |= 1;
        this.name_ = yVar;
        onChanged();
        return this;
    }

    public h setTimeStamp(long j16) {
        this.bitField0_ |= 64;
        this.timeStamp_ = j16;
        onChanged();
        return this;
    }

    public h setValues(int i16, String str) {
        str.getClass();
        ensureValuesIsMutable();
        this.values_.set(i16, str);
        onChanged();
        return this;
    }

    @Override // pf.j
    public j9 getExpandsList() {
        return this.expands_.b();
    }

    @Override // pf.j
    public j9 getKeysList() {
        return this.keys_.b();
    }

    @Override // pf.j
    public j9 getValuesList() {
        return this.values_.b();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public h addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public i build() {
        i iVarBuildPartial = buildPartial();
        if (iVarBuildPartial.isInitialized()) {
            return iVarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) iVarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public i buildPartial() {
        i iVar = new i(this);
        int i16 = this.bitField0_;
        int i17 = (i16 & 1) != 0 ? 1 : 0;
        iVar.name_ = this.name_;
        if ((i16 & 2) != 0) {
            i17 |= 2;
        }
        iVar.errorCode_ = this.errorCode_;
        if ((i16 & 4) != 0) {
            i17 |= 4;
        }
        iVar.errorMessage_ = this.errorMessage_;
        if ((this.bitField0_ & 8) != 0) {
            this.keys_ = this.keys_.b();
            this.bitField0_ &= -9;
        }
        iVar.keys_ = this.keys_;
        if ((this.bitField0_ & 16) != 0) {
            this.values_ = this.values_.b();
            this.bitField0_ &= -17;
        }
        iVar.values_ = this.values_;
        if ((this.bitField0_ & 32) != 0) {
            this.expands_ = this.expands_.b();
            this.bitField0_ &= -33;
        }
        iVar.expands_ = this.expands_;
        if ((i16 & 64) != 0) {
            iVar.timeStamp_ = this.timeStamp_;
            i17 |= 8;
        }
        iVar.bitField0_ = i17;
        onBuilt();
        return iVar;
    }

    @Override // com.google.protobuf.q5
    public h clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public i getDefaultInstanceForType() {
        return i.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public h setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public h setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final h setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public h m333clearOneof(g4 g4Var) {
        super.m333clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final h m338mergeUnknownFields(wa waVar) {
        return (h) super.m338mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public h m332clear() {
        super.m332clear();
        this.name_ = "";
        int i16 = this.bitField0_ & (-2);
        this.errorCode_ = "";
        this.errorMessage_ = "";
        int i17 = i16 & (-3) & (-5);
        this.bitField0_ = i17;
        g7 g7Var = f7.f26702f;
        this.keys_ = g7Var;
        this.values_ = g7Var;
        this.expands_ = g7Var;
        this.timeStamp_ = 0L;
        this.bitField0_ = i17 & (-9) & (-17) & (-33) & (-65);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public h m345clone() {
        return (h) super.m337clone();
    }

    private h(r5 r5Var) {
        super(r5Var);
        this.name_ = "";
        this.errorCode_ = "";
        this.errorMessage_ = "";
        g7 g7Var = f7.f26702f;
        this.keys_ = g7Var;
        this.values_ = g7Var;
        this.expands_ = g7Var;
        maybeForceBuilderInitialization();
    }
}
