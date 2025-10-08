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
public final class e0 extends q5 implements g0 {
    private int bitField0_;
    private g7 keys_;
    private g7 values_;

    private e0() {
        super(null);
        g7 g7Var = f7.f26702f;
        this.keys_ = g7Var;
        this.values_ = g7Var;
        maybeForceBuilderInitialization();
    }

    private void ensureKeysIsMutable() {
        if ((this.bitField0_ & 1) == 0) {
            this.keys_ = new f7(this.keys_);
            this.bitField0_ |= 1;
        }
    }

    private void ensureValuesIsMutable() {
        if ((this.bitField0_ & 2) == 0) {
            this.values_ = new f7(this.values_);
            this.bitField0_ |= 2;
        }
    }

    public static final r3 getDescriptor() {
        return y0.f326854m;
    }

    private void maybeForceBuilderInitialization() {
        boolean unused = l6.alwaysUseFieldBuilders;
    }

    public e0 addAllKeys(Iterable<String> iterable) {
        ensureKeysIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.keys_);
        onChanged();
        return this;
    }

    public e0 addAllValues(Iterable<String> iterable) {
        ensureValuesIsMutable();
        com.google.protobuf.e.addAll((Iterable) iterable, (List) this.values_);
        onChanged();
        return this;
    }

    public e0 addKeys(String str) {
        str.getClass();
        ensureKeysIsMutable();
        this.keys_.add(str);
        onChanged();
        return this;
    }

    public e0 addKeysBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        ensureKeysIsMutable();
        this.keys_.i(yVar);
        onChanged();
        return this;
    }

    public e0 addValues(String str) {
        str.getClass();
        ensureValuesIsMutable();
        this.values_.add(str);
        onChanged();
        return this;
    }

    public e0 addValuesBytes(com.google.protobuf.y yVar) {
        yVar.getClass();
        ensureValuesIsMutable();
        this.values_.i(yVar);
        onChanged();
        return this;
    }

    public e0 clearKeys() {
        this.keys_ = f7.f26702f;
        this.bitField0_ &= -2;
        onChanged();
        return this;
    }

    public e0 clearValues() {
        this.values_ = f7.f26702f;
        this.bitField0_ &= -3;
        onChanged();
        return this;
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return y0.f326854m;
    }

    @Override // pf.g0
    public String getKeys(int i16) {
        return (String) this.keys_.get(i16);
    }

    @Override // pf.g0
    public com.google.protobuf.y getKeysBytes(int i16) {
        return this.keys_.f(i16);
    }

    @Override // pf.g0
    public int getKeysCount() {
        return this.keys_.size();
    }

    @Override // pf.g0
    public String getValues(int i16) {
        return (String) this.values_.get(i16);
    }

    @Override // pf.g0
    public com.google.protobuf.y getValuesBytes(int i16) {
        return this.values_.f(i16);
    }

    @Override // pf.g0
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // com.google.protobuf.q5
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = y0.f326855n;
        j6Var.c(f0.class, e0.class);
        return j6Var;
    }

    public e0 setKeys(int i16, String str) {
        str.getClass();
        ensureKeysIsMutable();
        this.keys_.set(i16, str);
        onChanged();
        return this;
    }

    public e0 setValues(int i16, String str) {
        str.getClass();
        ensureValuesIsMutable();
        this.values_.set(i16, str);
        onChanged();
        return this;
    }

    @Override // pf.g0
    public j9 getKeysList() {
        return this.keys_.b();
    }

    @Override // pf.g0
    public j9 getValuesList() {
        return this.values_.b();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public e0 addRepeatedField(b4 b4Var, Object obj) {
        super.addRepeatedField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public f0 build() {
        f0 f0VarBuildPartial = buildPartial();
        if (f0VarBuildPartial.isInitialized()) {
            return f0VarBuildPartial;
        }
        throw com.google.protobuf.a.newUninitializedMessageException((k8) f0VarBuildPartial);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public f0 buildPartial() {
        f0 f0Var = new f0(this);
        if ((this.bitField0_ & 1) != 0) {
            this.keys_ = this.keys_.b();
            this.bitField0_ &= -2;
        }
        f0Var.keys_ = this.keys_;
        if ((this.bitField0_ & 2) != 0) {
            this.values_ = this.values_.b();
            this.bitField0_ &= -3;
        }
        f0Var.values_ = this.values_;
        onBuilt();
        return f0Var;
    }

    @Override // com.google.protobuf.q5
    public e0 clearField(b4 b4Var) {
        super.clearField(b4Var);
        return this;
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public f0 getDefaultInstanceForType() {
        return f0.getDefaultInstance();
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public e0 setField(b4 b4Var, Object obj) {
        super.setField(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.q5
    public e0 setRepeatedField(b4 b4Var, int i16, Object obj) {
        super.setRepeatedField(b4Var, i16, obj);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.j8
    public final e0 setUnknownFields(wa waVar) {
        super.setUnknownFields(waVar);
        return this;
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e0 m341clearOneof(g4 g4Var) {
        super.m341clearOneof(g4Var);
        return this;
    }

    @Override // com.google.protobuf.q5, com.google.protobuf.a
    /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
    public final e0 m346mergeUnknownFields(wa waVar) {
        return (e0) super.m346mergeUnknownFields(waVar);
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e0 m340clear() {
        super.m340clear();
        g7 g7Var = f7.f26702f;
        this.keys_ = g7Var;
        int i16 = this.bitField0_ & (-2);
        this.values_ = g7Var;
        this.bitField0_ = i16 & (-3);
        return this;
    }

    private e0(r5 r5Var) {
        super(r5Var);
        g7 g7Var = f7.f26702f;
        this.keys_ = g7Var;
        this.values_ = g7Var;
        maybeForceBuilderInitialization();
    }

    @Override // com.google.protobuf.q5
    /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e0 m337clone() {
        return (e0) super.m345clone();
    }
}
